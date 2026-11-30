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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements t73 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private t73 assetDataSource;
    private final t73 baseDataSource;
    private t73 contentDataSource;
    private final Context context;
    private t73 dataSchemeDataSource;
    private t73 dataSource;
    private t73 encryptedFileDataSource;
    private t73 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private t73 rawResourceDataSource;
    private t73 rtmpDataSource;
    private je4 streamLoadOperation;
    private final List<t6c> transferListeners;

    public ExtendedDefaultDataSource(Context context, t73 t73Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        t73Var.getClass();
        this.baseDataSource = t73Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(t73 t73Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            t73Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private t73 getAssetDataSource() {
        if (this.assetDataSource == null) {
            kx kxVar = new kx(this.context);
            this.assetDataSource = kxVar;
            addListenersToDataSource(kxVar);
        }
        return this.assetDataSource;
    }

    private t73 getContentDataSource() {
        if (this.contentDataSource == null) {
            ew2 ew2Var = new ew2(this.context);
            this.contentDataSource = ew2Var;
            addListenersToDataSource(ew2Var);
        }
        return this.contentDataSource;
    }

    private t73 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            m73 m73Var = new m73(false);
            this.dataSchemeDataSource = m73Var;
            addListenersToDataSource(m73Var);
        }
        return this.dataSchemeDataSource;
    }

    private t73 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private t73 getFileDataSource() {
        if (this.fileDataSource == null) {
            yb4 yb4Var = new yb4(false);
            this.fileDataSource = yb4Var;
            addListenersToDataSource(yb4Var);
        }
        return this.fileDataSource;
    }

    private t73 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            l69 l69Var = new l69(this.context);
            this.rawResourceDataSource = l69Var;
            addListenersToDataSource(l69Var);
        }
        return this.rawResourceDataSource;
    }

    private t73 getRtmpDataSource() {
        t73 t73Var = this.rtmpDataSource;
        if (t73Var != null) {
            return t73Var;
        }
        try {
            t73 t73Var2 = (t73) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = t73Var2;
            addListenersToDataSource(t73Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            fhc.g("Error instantiating RTMP extension", e);
            return null;
        }
        t73 t73Var3 = this.rtmpDataSource;
        if (t73Var3 != null) {
            return t73Var3;
        }
        t73 t73Var4 = this.baseDataSource;
        this.rtmpDataSource = t73Var4;
        return t73Var4;
    }

    private t73 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            je4 je4Var = new je4();
            this.streamLoadOperation = je4Var;
            addListenersToDataSource(je4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(t73 t73Var, t6c t6cVar) {
        if (t73Var != null) {
            t73Var.addTransferListener(t6cVar);
        }
    }

    @Override // t73
    public void addTransferListener(t6c t6cVar) {
        this.baseDataSource.addTransferListener(t6cVar);
        this.transferListeners.add(t6cVar);
        maybeAddListenerToDataSource(this.fileDataSource, t6cVar);
        maybeAddListenerToDataSource(this.assetDataSource, t6cVar);
        maybeAddListenerToDataSource(this.contentDataSource, t6cVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, t6cVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, t6cVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, t6cVar);
    }

    @Override // t73
    public void close() {
        t73 t73Var = this.dataSource;
        if (t73Var != null) {
            try {
                t73Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // t73
    public Map<String, List<String>> getResponseHeaders() {
        t73 t73Var = this.dataSource;
        return t73Var == null ? Collections.EMPTY_MAP : t73Var.getResponseHeaders();
    }

    @Override // t73
    public Uri getUri() {
        t73 t73Var = this.dataSource;
        if (t73Var == null) {
            return null;
        }
        return t73Var.getUri();
    }

    @Override // t73
    public long open(z73 z73Var) {
        t73 fileDataSource;
        u0f.p(this.dataSource == null);
        Uri uri = z73Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(z73Var.a.toString().substring(8)));
            y73 a = z73Var.a();
            a.a = uri;
            z73Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = egc.a;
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
        return fileDataSource.open(z73Var);
    }

    @Override // l73
    public int read(byte[] bArr, int i, int i2) {
        t73 t73Var = this.dataSource;
        t73Var.getClass();
        return t73Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new bc3(str, i, i2, z, new wn4()), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, t6c t6cVar, t73 t73Var, LongSparseArray<Uri> longSparseArray) {
        this(context, t73Var, longSparseArray);
        if (t6cVar != null) {
            this.transferListeners.add(t6cVar);
            t73Var.addTransferListener(t6cVar);
        }
    }
}
