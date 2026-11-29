package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements p83 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private p83 assetDataSource;
    private final p83 baseDataSource;
    private p83 contentDataSource;
    private final Context context;
    private p83 dataSchemeDataSource;
    private p83 dataSource;
    private p83 encryptedFileDataSource;
    private p83 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private p83 rawResourceDataSource;
    private p83 rtmpDataSource;
    private ke4 streamLoadOperation;
    private final List<w5c> transferListeners;

    public ExtendedDefaultDataSource(Context context, p83 p83Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        p83Var.getClass();
        this.baseDataSource = p83Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(p83 p83Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            p83Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private p83 getAssetDataSource() {
        if (this.assetDataSource == null) {
            ly lyVar = new ly(this.context);
            this.assetDataSource = lyVar;
            addListenersToDataSource(lyVar);
        }
        return this.assetDataSource;
    }

    private p83 getContentDataSource() {
        if (this.contentDataSource == null) {
            zw2 zw2Var = new zw2(this.context);
            this.contentDataSource = zw2Var;
            addListenersToDataSource(zw2Var);
        }
        return this.contentDataSource;
    }

    private p83 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            i83 i83Var = new i83(false);
            this.dataSchemeDataSource = i83Var;
            addListenersToDataSource(i83Var);
        }
        return this.dataSchemeDataSource;
    }

    private p83 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private p83 getFileDataSource() {
        if (this.fileDataSource == null) {
            zb4 zb4Var = new zb4(false);
            this.fileDataSource = zb4Var;
            addListenersToDataSource(zb4Var);
        }
        return this.fileDataSource;
    }

    private p83 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            m59 m59Var = new m59(this.context);
            this.rawResourceDataSource = m59Var;
            addListenersToDataSource(m59Var);
        }
        return this.rawResourceDataSource;
    }

    private p83 getRtmpDataSource() {
        p83 p83Var = this.rtmpDataSource;
        if (p83Var != null) {
            return p83Var;
        }
        try {
            p83 p83Var2 = (p83) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = p83Var2;
            addListenersToDataSource(p83Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            okb.h("Error instantiating RTMP extension", e);
            return null;
        }
        p83 p83Var3 = this.rtmpDataSource;
        if (p83Var3 != null) {
            return p83Var3;
        }
        p83 p83Var4 = this.baseDataSource;
        this.rtmpDataSource = p83Var4;
        return p83Var4;
    }

    private p83 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            ke4 ke4Var = new ke4();
            this.streamLoadOperation = ke4Var;
            addListenersToDataSource(ke4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(p83 p83Var, w5c w5cVar) {
        if (p83Var != null) {
            p83Var.addTransferListener(w5cVar);
        }
    }

    @Override // p83
    public void addTransferListener(w5c w5cVar) {
        this.baseDataSource.addTransferListener(w5cVar);
        this.transferListeners.add(w5cVar);
        maybeAddListenerToDataSource(this.fileDataSource, w5cVar);
        maybeAddListenerToDataSource(this.assetDataSource, w5cVar);
        maybeAddListenerToDataSource(this.contentDataSource, w5cVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, w5cVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, w5cVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, w5cVar);
    }

    @Override // p83
    public void close() {
        p83 p83Var = this.dataSource;
        if (p83Var != null) {
            try {
                p83Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // p83
    public Map<String, List<String>> getResponseHeaders() {
        p83 p83Var = this.dataSource;
        return p83Var == null ? Collections.EMPTY_MAP : p83Var.getResponseHeaders();
    }

    @Override // p83
    public Uri getUri() {
        p83 p83Var = this.dataSource;
        if (p83Var == null) {
            return null;
        }
        return p83Var.getUri();
    }

    @Override // p83
    public long open(v83 v83Var) {
        p83 fileDataSource;
        kze.p(this.dataSource == null);
        Uri uri = v83Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(v83Var.a.toString().substring(8)));
            u83 a = v83Var.a();
            a.a = uri;
            v83Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ifc.a;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                fileDataSource = getAssetDataSource();
                this.dataSource = fileDataSource;
            } else if (uri.getPath().endsWith(".enc")) {
                fileDataSource = getEncryptedFileDataSource();
                this.dataSource = fileDataSource;
            } else {
                fileDataSource = getFileDataSource();
                this.dataSource = fileDataSource;
            }
        } else if ("tg".equals(scheme)) {
            fileDataSource = getStreamDataSource();
            this.dataSource = fileDataSource;
        } else if (SCHEME_ASSET.equals(scheme)) {
            fileDataSource = getAssetDataSource();
            this.dataSource = fileDataSource;
        } else if (SCHEME_CONTENT.equals(scheme)) {
            fileDataSource = getContentDataSource();
            this.dataSource = fileDataSource;
        } else if (SCHEME_RTMP.equals(scheme)) {
            fileDataSource = getRtmpDataSource();
            this.dataSource = fileDataSource;
        } else if ("data".equals(scheme)) {
            fileDataSource = getDataSchemeDataSource();
            this.dataSource = fileDataSource;
        } else if (SCHEME_RAW.equals(scheme)) {
            fileDataSource = getRawResourceDataSource();
            this.dataSource = fileDataSource;
        } else {
            fileDataSource = this.baseDataSource;
            this.dataSource = fileDataSource;
        }
        return fileDataSource.open(v83Var);
    }

    @Override // h83
    public int read(byte[] bArr, int i, int i2) {
        p83 p83Var = this.dataSource;
        p83Var.getClass();
        return p83Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new xc3(str, i, i2, z, new do4()), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, w5c w5cVar, p83 p83Var, LongSparseArray<Uri> longSparseArray) {
        this(context, p83Var, longSparseArray);
        if (w5cVar != null) {
            this.transferListeners.add(w5cVar);
            p83Var.addTransferListener(w5cVar);
        }
    }
}
