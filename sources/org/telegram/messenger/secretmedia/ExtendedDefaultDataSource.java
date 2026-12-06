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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements l93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private l93 assetDataSource;
    private final l93 baseDataSource;
    private l93 contentDataSource;
    private final Context context;
    private l93 dataSchemeDataSource;
    private l93 dataSource;
    private l93 encryptedFileDataSource;
    private l93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private l93 rawResourceDataSource;
    private l93 rtmpDataSource;
    private og4 streamLoadOperation;
    private final List<nac> transferListeners;

    public ExtendedDefaultDataSource(Context context, l93 l93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        l93Var.getClass();
        this.baseDataSource = l93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(l93 l93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            l93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private l93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            dy dyVar = new dy(this.context);
            this.assetDataSource = dyVar;
            addListenersToDataSource(dyVar);
        }
        return this.assetDataSource;
    }

    private l93 getContentDataSource() {
        if (this.contentDataSource == null) {
            vx2 vx2Var = new vx2(this.context);
            this.contentDataSource = vx2Var;
            addListenersToDataSource(vx2Var);
        }
        return this.contentDataSource;
    }

    private l93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            e93 e93Var = new e93(false);
            this.dataSchemeDataSource = e93Var;
            addListenersToDataSource(e93Var);
        }
        return this.dataSchemeDataSource;
    }

    private l93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private l93 getFileDataSource() {
        if (this.fileDataSource == null) {
            ce4 ce4Var = new ce4(false);
            this.fileDataSource = ce4Var;
            addListenersToDataSource(ce4Var);
        }
        return this.fileDataSource;
    }

    private l93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            z99 z99Var = new z99(this.context);
            this.rawResourceDataSource = z99Var;
            addListenersToDataSource(z99Var);
        }
        return this.rawResourceDataSource;
    }

    private l93 getRtmpDataSource() {
        l93 l93Var = this.rtmpDataSource;
        if (l93Var != null) {
            return l93Var;
        }
        try {
            l93 l93Var2 = (l93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = l93Var2;
            addListenersToDataSource(l93Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            lec.g("Error instantiating RTMP extension", e);
            return null;
        }
        l93 l93Var3 = this.rtmpDataSource;
        if (l93Var3 != null) {
            return l93Var3;
        }
        l93 l93Var4 = this.baseDataSource;
        this.rtmpDataSource = l93Var4;
        return l93Var4;
    }

    private l93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            og4 og4Var = new og4();
            this.streamLoadOperation = og4Var;
            addListenersToDataSource(og4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(l93 l93Var, nac nacVar) {
        if (l93Var != null) {
            l93Var.addTransferListener(nacVar);
        }
    }

    @Override // l93
    public void addTransferListener(nac nacVar) {
        this.baseDataSource.addTransferListener(nacVar);
        this.transferListeners.add(nacVar);
        maybeAddListenerToDataSource(this.fileDataSource, nacVar);
        maybeAddListenerToDataSource(this.assetDataSource, nacVar);
        maybeAddListenerToDataSource(this.contentDataSource, nacVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, nacVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, nacVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, nacVar);
    }

    @Override // l93
    public void close() {
        l93 l93Var = this.dataSource;
        if (l93Var != null) {
            try {
                l93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // l93
    public Map<String, List<String>> getResponseHeaders() {
        l93 l93Var = this.dataSource;
        return l93Var == null ? Collections.EMPTY_MAP : l93Var.getResponseHeaders();
    }

    @Override // l93
    public Uri getUri() {
        l93 l93Var = this.dataSource;
        if (l93Var == null) {
            return null;
        }
        return l93Var.getUri();
    }

    @Override // l93
    public long open(r93 r93Var) {
        l93 fileDataSource;
        u4f.p(this.dataSource == null);
        Uri uri = r93Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(r93Var.a.toString().substring(8)));
            q93 a = r93Var.a();
            a.a = uri;
            r93Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = dkc.a;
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
        return fileDataSource.open(r93Var);
    }

    @Override // d93
    public int read(byte[] bArr, int i, int i2) {
        l93 l93Var = this.dataSource;
        l93Var.getClass();
        return l93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new ud3(str, i, i2, z, new et4((byte) 3)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, nac nacVar, l93 l93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, l93Var, longSparseArray);
        if (nacVar != null) {
            this.transferListeners.add(nacVar);
            l93Var.addTransferListener(nacVar);
        }
    }
}
