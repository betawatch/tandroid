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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements i93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private i93 assetDataSource;
    private final i93 baseDataSource;
    private i93 contentDataSource;
    private final Context context;
    private i93 dataSchemeDataSource;
    private i93 dataSource;
    private i93 encryptedFileDataSource;
    private i93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private i93 rawResourceDataSource;
    private i93 rtmpDataSource;
    private ci4 streamLoadOperation;
    private final List<b1f> transferListeners;

    public ExtendedDefaultDataSource(Context context, i93 i93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        i93Var.getClass();
        this.baseDataSource = i93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(i93 i93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            i93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private i93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            ty tyVar = new ty(this.context);
            this.assetDataSource = tyVar;
            addListenersToDataSource(tyVar);
        }
        return this.assetDataSource;
    }

    private i93 getContentDataSource() {
        if (this.contentDataSource == null) {
            rx2 rx2Var = new rx2(this.context);
            this.contentDataSource = rx2Var;
            addListenersToDataSource(rx2Var);
        }
        return this.contentDataSource;
    }

    private i93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            b93 b93Var = new b93(false);
            this.dataSchemeDataSource = b93Var;
            addListenersToDataSource(b93Var);
        }
        return this.dataSchemeDataSource;
    }

    private i93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private i93 getFileDataSource() {
        if (this.fileDataSource == null) {
            pf4 pf4Var = new pf4(false);
            this.fileDataSource = pf4Var;
            addListenersToDataSource(pf4Var);
        }
        return this.fileDataSource;
    }

    private i93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            fd9 fd9Var = new fd9(this.context);
            this.rawResourceDataSource = fd9Var;
            addListenersToDataSource(fd9Var);
        }
        return this.rawResourceDataSource;
    }

    private i93 getRtmpDataSource() {
        i93 i93Var = this.rtmpDataSource;
        if (i93Var != null) {
            return i93Var;
        }
        try {
            i93 i93Var2 = (i93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = i93Var2;
            addListenersToDataSource(i93Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            cze.g("Error instantiating RTMP extension", e);
            return null;
        }
        i93 i93Var3 = this.rtmpDataSource;
        if (i93Var3 != null) {
            return i93Var3;
        }
        i93 i93Var4 = this.baseDataSource;
        this.rtmpDataSource = i93Var4;
        return i93Var4;
    }

    private i93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            ci4 ci4Var = new ci4();
            this.streamLoadOperation = ci4Var;
            addListenersToDataSource(ci4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(i93 i93Var, b1f b1fVar) {
        if (i93Var != null) {
            i93Var.addTransferListener(b1fVar);
        }
    }

    @Override // i93
    public void addTransferListener(b1f b1fVar) {
        this.baseDataSource.addTransferListener(b1fVar);
        this.transferListeners.add(b1fVar);
        maybeAddListenerToDataSource(this.fileDataSource, b1fVar);
        maybeAddListenerToDataSource(this.assetDataSource, b1fVar);
        maybeAddListenerToDataSource(this.contentDataSource, b1fVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, b1fVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, b1fVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, b1fVar);
    }

    @Override // i93
    public void close() {
        i93 i93Var = this.dataSource;
        if (i93Var != null) {
            try {
                i93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // i93
    public Map<String, List<String>> getResponseHeaders() {
        i93 i93Var = this.dataSource;
        return i93Var == null ? Collections.EMPTY_MAP : i93Var.getResponseHeaders();
    }

    @Override // i93
    public Uri getUri() {
        i93 i93Var = this.dataSource;
        if (i93Var == null) {
            return null;
        }
        return i93Var.getUri();
    }

    @Override // i93
    public long open(o93 o93Var) {
        i93 fileDataSource;
        wyh.q(this.dataSource == null);
        Uri uri = o93Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(o93Var.a.toString().substring(8)));
            n93 a = o93Var.a();
            a.a = uri;
            o93Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = lbf.a;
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
        return fileDataSource.open(o93Var);
    }

    @Override // a93
    public int read(byte[] bArr, int i, int i2) {
        i93 i93Var = this.dataSource;
        i93Var.getClass();
        return i93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new he3(str, i, i2, z, new kf4((byte) 8)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, b1f b1fVar, i93 i93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, i93Var, longSparseArray);
        if (b1fVar != null) {
            this.transferListeners.add(b1fVar);
            i93Var.addTransferListener(b1fVar);
        }
    }
}
