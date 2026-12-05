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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements g93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private g93 assetDataSource;
    private final g93 baseDataSource;
    private g93 contentDataSource;
    private final Context context;
    private g93 dataSchemeDataSource;
    private g93 dataSource;
    private g93 encryptedFileDataSource;
    private g93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private g93 rawResourceDataSource;
    private g93 rtmpDataSource;
    private kg4 streamLoadOperation;
    private final List<hac> transferListeners;

    public ExtendedDefaultDataSource(Context context, g93 g93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        g93Var.getClass();
        this.baseDataSource = g93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(g93 g93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            g93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private g93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            xx xxVar = new xx(this.context);
            this.assetDataSource = xxVar;
            addListenersToDataSource(xxVar);
        }
        return this.assetDataSource;
    }

    private g93 getContentDataSource() {
        if (this.contentDataSource == null) {
            qx2 qx2Var = new qx2(this.context);
            this.contentDataSource = qx2Var;
            addListenersToDataSource(qx2Var);
        }
        return this.contentDataSource;
    }

    private g93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            z83 z83Var = new z83(false);
            this.dataSchemeDataSource = z83Var;
            addListenersToDataSource(z83Var);
        }
        return this.dataSchemeDataSource;
    }

    private g93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private g93 getFileDataSource() {
        if (this.fileDataSource == null) {
            yd4 yd4Var = new yd4(false);
            this.fileDataSource = yd4Var;
            addListenersToDataSource(yd4Var);
        }
        return this.fileDataSource;
    }

    private g93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            q99 q99Var = new q99(this.context);
            this.rawResourceDataSource = q99Var;
            addListenersToDataSource(q99Var);
        }
        return this.rawResourceDataSource;
    }

    private g93 getRtmpDataSource() {
        g93 g93Var = this.rtmpDataSource;
        if (g93Var != null) {
            return g93Var;
        }
        try {
            g93 g93Var2 = (g93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = g93Var2;
            addListenersToDataSource(g93Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            ucc.g("Error instantiating RTMP extension", e);
            return null;
        }
        g93 g93Var3 = this.rtmpDataSource;
        if (g93Var3 != null) {
            return g93Var3;
        }
        g93 g93Var4 = this.baseDataSource;
        this.rtmpDataSource = g93Var4;
        return g93Var4;
    }

    private g93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            kg4 kg4Var = new kg4();
            this.streamLoadOperation = kg4Var;
            addListenersToDataSource(kg4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(g93 g93Var, hac hacVar) {
        if (g93Var != null) {
            g93Var.addTransferListener(hacVar);
        }
    }

    @Override // g93
    public void addTransferListener(hac hacVar) {
        this.baseDataSource.addTransferListener(hacVar);
        this.transferListeners.add(hacVar);
        maybeAddListenerToDataSource(this.fileDataSource, hacVar);
        maybeAddListenerToDataSource(this.assetDataSource, hacVar);
        maybeAddListenerToDataSource(this.contentDataSource, hacVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, hacVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, hacVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, hacVar);
    }

    @Override // g93
    public void close() {
        g93 g93Var = this.dataSource;
        if (g93Var != null) {
            try {
                g93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // g93
    public Map<String, List<String>> getResponseHeaders() {
        g93 g93Var = this.dataSource;
        return g93Var == null ? Collections.EMPTY_MAP : g93Var.getResponseHeaders();
    }

    @Override // g93
    public Uri getUri() {
        g93 g93Var = this.dataSource;
        if (g93Var == null) {
            return null;
        }
        return g93Var.getUri();
    }

    @Override // g93
    public long open(m93 m93Var) {
        g93 fileDataSource;
        q4f.p(this.dataSource == null);
        Uri uri = m93Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(m93Var.a.toString().substring(8)));
            l93 a = m93Var.a();
            a.a = uri;
            m93Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = wjc.a;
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
        return fileDataSource.open(m93Var);
    }

    @Override // y83
    public int read(byte[] bArr, int i, int i2) {
        g93 g93Var = this.dataSource;
        g93Var.getClass();
        return g93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new od3(str, i, i2, z, new cq4()), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, hac hacVar, g93 g93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, g93Var, longSparseArray);
        if (hacVar != null) {
            this.transferListeners.add(hacVar);
            g93Var.addTransferListener(hacVar);
        }
    }
}
