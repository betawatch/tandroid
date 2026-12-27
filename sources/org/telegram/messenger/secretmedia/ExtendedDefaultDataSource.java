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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements dc3 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private dc3 assetDataSource;
    private final dc3 baseDataSource;
    private dc3 contentDataSource;
    private final Context context;
    private dc3 dataSchemeDataSource;
    private dc3 dataSource;
    private dc3 encryptedFileDataSource;
    private dc3 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private dc3 rawResourceDataSource;
    private dc3 rtmpDataSource;
    private tl4 streamLoadOperation;
    private final List<k5e> transferListeners;

    public ExtendedDefaultDataSource(Context context, dc3 dc3Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        dc3Var.getClass();
        this.baseDataSource = dc3Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(dc3 dc3Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            dc3Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private dc3 getAssetDataSource() {
        if (this.assetDataSource == null) {
            iz izVar = new iz(this.context);
            this.assetDataSource = izVar;
            addListenersToDataSource(izVar);
        }
        return this.assetDataSource;
    }

    private dc3 getContentDataSource() {
        if (this.contentDataSource == null) {
            i03 i03Var = new i03(this.context);
            this.contentDataSource = i03Var;
            addListenersToDataSource(i03Var);
        }
        return this.contentDataSource;
    }

    private dc3 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            wb3 wb3Var = new wb3(false);
            this.dataSchemeDataSource = wb3Var;
            addListenersToDataSource(wb3Var);
        }
        return this.dataSchemeDataSource;
    }

    private dc3 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private dc3 getFileDataSource() {
        if (this.fileDataSource == null) {
            fj4 fj4Var = new fj4(false);
            this.fileDataSource = fj4Var;
            addListenersToDataSource(fj4Var);
        }
        return this.fileDataSource;
    }

    private dc3 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            nj9 nj9Var = new nj9(this.context);
            this.rawResourceDataSource = nj9Var;
            addListenersToDataSource(nj9Var);
        }
        return this.rawResourceDataSource;
    }

    private dc3 getRtmpDataSource() {
        dc3 dc3Var = this.rtmpDataSource;
        if (dc3Var != null) {
            return dc3Var;
        }
        try {
            dc3 dc3Var2 = (dc3) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = dc3Var2;
            addListenersToDataSource(dc3Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            mvd.h("Error instantiating RTMP extension", e);
            return null;
        }
        dc3 dc3Var3 = this.rtmpDataSource;
        if (dc3Var3 != null) {
            return dc3Var3;
        }
        dc3 dc3Var4 = this.baseDataSource;
        this.rtmpDataSource = dc3Var4;
        return dc3Var4;
    }

    private dc3 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            tl4 tl4Var = new tl4();
            this.streamLoadOperation = tl4Var;
            addListenersToDataSource(tl4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(dc3 dc3Var, k5e k5eVar) {
        if (dc3Var != null) {
            dc3Var.addTransferListener(k5eVar);
        }
    }

    @Override // dc3
    public void addTransferListener(k5e k5eVar) {
        this.baseDataSource.addTransferListener(k5eVar);
        this.transferListeners.add(k5eVar);
        maybeAddListenerToDataSource(this.fileDataSource, k5eVar);
        maybeAddListenerToDataSource(this.assetDataSource, k5eVar);
        maybeAddListenerToDataSource(this.contentDataSource, k5eVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, k5eVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, k5eVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, k5eVar);
    }

    @Override // dc3
    public void close() {
        dc3 dc3Var = this.dataSource;
        if (dc3Var != null) {
            try {
                dc3Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // dc3
    public Map<String, List<String>> getResponseHeaders() {
        dc3 dc3Var = this.dataSource;
        return dc3Var == null ? Collections.EMPTY_MAP : dc3Var.getResponseHeaders();
    }

    @Override // dc3
    public Uri getUri() {
        dc3 dc3Var = this.dataSource;
        if (dc3Var == null) {
            return null;
        }
        return dc3Var.getUri();
    }

    @Override // dc3
    public long open(jc3 jc3Var) {
        dc3 fileDataSource;
        v2h.q(this.dataSource == null);
        Uri uri = jc3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(jc3Var.a.toString().substring(8)));
            ic3 a = jc3Var.a();
            a.a = uri;
            jc3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ufe.a;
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
        return fileDataSource.open(jc3Var);
    }

    @Override // vb3
    public int read(byte[] bArr, int i, int i2) {
        dc3 dc3Var = this.dataSource;
        dc3Var.getClass();
        return dc3Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new ah3(str, i, i2, z, new ts4((byte) 5)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, k5e k5eVar, dc3 dc3Var, LongSparseArray<Uri> longSparseArray) {
        this(context, dc3Var, longSparseArray);
        if (k5eVar != null) {
            this.transferListeners.add(k5eVar);
            dc3Var.addTransferListener(k5eVar);
        }
    }
}
