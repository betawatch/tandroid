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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements x93 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private x93 assetDataSource;
    private final x93 baseDataSource;
    private x93 contentDataSource;
    private final Context context;
    private x93 dataSchemeDataSource;
    private x93 dataSource;
    private x93 encryptedFileDataSource;
    private x93 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private x93 rawResourceDataSource;
    private x93 rtmpDataSource;
    private fh4 streamLoadOperation;
    private final List<ufc> transferListeners;

    public ExtendedDefaultDataSource(Context context, x93 x93Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        x93Var.getClass();
        this.baseDataSource = x93Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(x93 x93Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            x93Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private x93 getAssetDataSource() {
        if (this.assetDataSource == null) {
            iy iyVar = new iy(this.context);
            this.assetDataSource = iyVar;
            addListenersToDataSource(iyVar);
        }
        return this.assetDataSource;
    }

    private x93 getContentDataSource() {
        if (this.contentDataSource == null) {
            gy2 gy2Var = new gy2(this.context);
            this.contentDataSource = gy2Var;
            addListenersToDataSource(gy2Var);
        }
        return this.contentDataSource;
    }

    private x93 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            q93 q93Var = new q93(false);
            this.dataSchemeDataSource = q93Var;
            addListenersToDataSource(q93Var);
        }
        return this.dataSchemeDataSource;
    }

    private x93 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private x93 getFileDataSource() {
        if (this.fileDataSource == null) {
            te4 te4Var = new te4(false);
            this.fileDataSource = te4Var;
            addListenersToDataSource(te4Var);
        }
        return this.fileDataSource;
    }

    private x93 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            yd9 yd9Var = new yd9(this.context);
            this.rawResourceDataSource = yd9Var;
            addListenersToDataSource(yd9Var);
        }
        return this.rawResourceDataSource;
    }

    private x93 getRtmpDataSource() {
        x93 x93Var = this.rtmpDataSource;
        if (x93Var != null) {
            return x93Var;
        }
        try {
            x93 x93Var2 = (x93) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = x93Var2;
            addListenersToDataSource(x93Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            gic.h("Error instantiating RTMP extension", e);
            return null;
        }
        x93 x93Var3 = this.rtmpDataSource;
        if (x93Var3 != null) {
            return x93Var3;
        }
        x93 x93Var4 = this.baseDataSource;
        this.rtmpDataSource = x93Var4;
        return x93Var4;
    }

    private x93 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            fh4 fh4Var = new fh4();
            this.streamLoadOperation = fh4Var;
            addListenersToDataSource(fh4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(x93 x93Var, ufc ufcVar) {
        if (x93Var != null) {
            x93Var.addTransferListener(ufcVar);
        }
    }

    @Override // x93
    public void addTransferListener(ufc ufcVar) {
        this.baseDataSource.addTransferListener(ufcVar);
        this.transferListeners.add(ufcVar);
        maybeAddListenerToDataSource(this.fileDataSource, ufcVar);
        maybeAddListenerToDataSource(this.assetDataSource, ufcVar);
        maybeAddListenerToDataSource(this.contentDataSource, ufcVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, ufcVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, ufcVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, ufcVar);
    }

    @Override // x93
    public void close() {
        x93 x93Var = this.dataSource;
        if (x93Var != null) {
            try {
                x93Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // x93
    public Map<String, List<String>> getResponseHeaders() {
        x93 x93Var = this.dataSource;
        return x93Var == null ? Collections.EMPTY_MAP : x93Var.getResponseHeaders();
    }

    @Override // x93
    public Uri getUri() {
        x93 x93Var = this.dataSource;
        if (x93Var == null) {
            return null;
        }
        return x93Var.getUri();
    }

    @Override // x93
    public long open(da3 da3Var) {
        x93 fileDataSource;
        uaf.p(this.dataSource == null);
        Uri uri = da3Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(da3Var.a.toString().substring(8)));
            ca3 a = da3Var.a();
            a.a = uri;
            da3Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = spc.a;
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
        return fileDataSource.open(da3Var);
    }

    @Override // p93
    public int read(byte[] bArr, int i, int i2) {
        x93 x93Var = this.dataSource;
        x93Var.getClass();
        return x93Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new ge3(str, i, i2, z, new xq4()), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, ufc ufcVar, x93 x93Var, LongSparseArray<Uri> longSparseArray) {
        this(context, x93Var, longSparseArray);
        if (ufcVar != null) {
            this.transferListeners.add(ufcVar);
            x93Var.addTransferListener(ufcVar);
        }
    }
}
