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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSource implements p63 {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "ExtendedDefaultDataSource";
    private p63 assetDataSource;
    private final p63 baseDataSource;
    private p63 contentDataSource;
    private final Context context;
    private p63 dataSchemeDataSource;
    private p63 dataSource;
    private p63 encryptedFileDataSource;
    private p63 fileDataSource;
    private final LongSparseArray<Uri> mtprotoUris;
    private p63 rawResourceDataSource;
    private p63 rtmpDataSource;
    private fe4 streamLoadOperation;
    private final List<m9f> transferListeners;

    public ExtendedDefaultDataSource(Context context, p63 p63Var, LongSparseArray<Uri> longSparseArray) {
        this.context = context.getApplicationContext();
        p63Var.getClass();
        this.baseDataSource = p63Var;
        this.transferListeners = new ArrayList();
        this.mtprotoUris = longSparseArray;
    }

    private void addListenersToDataSource(p63 p63Var) {
        for (int i = 0; i < this.transferListeners.size(); i++) {
            p63Var.addTransferListener(this.transferListeners.get(i));
        }
    }

    private p63 getAssetDataSource() {
        if (this.assetDataSource == null) {
            oy oyVar = new oy(this.context);
            this.assetDataSource = oyVar;
            addListenersToDataSource(oyVar);
        }
        return this.assetDataSource;
    }

    private p63 getContentDataSource() {
        if (this.contentDataSource == null) {
            ev2 ev2Var = new ev2(this.context);
            this.contentDataSource = ev2Var;
            addListenersToDataSource(ev2Var);
        }
        return this.contentDataSource;
    }

    private p63 getDataSchemeDataSource() {
        if (this.dataSchemeDataSource == null) {
            i63 i63Var = new i63(false);
            this.dataSchemeDataSource = i63Var;
            addListenersToDataSource(i63Var);
        }
        return this.dataSchemeDataSource;
    }

    private p63 getEncryptedFileDataSource() {
        if (this.encryptedFileDataSource == null) {
            EncryptedFileDataSource encryptedFileDataSource = new EncryptedFileDataSource();
            this.encryptedFileDataSource = encryptedFileDataSource;
            addListenersToDataSource(encryptedFileDataSource);
        }
        return this.encryptedFileDataSource;
    }

    private p63 getFileDataSource() {
        if (this.fileDataSource == null) {
            sb4 sb4Var = new sb4(false);
            this.fileDataSource = sb4Var;
            addListenersToDataSource(sb4Var);
        }
        return this.fileDataSource;
    }

    private p63 getRawResourceDataSource() {
        if (this.rawResourceDataSource == null) {
            j49 j49Var = new j49(this.context);
            this.rawResourceDataSource = j49Var;
            addListenersToDataSource(j49Var);
        }
        return this.rawResourceDataSource;
    }

    private p63 getRtmpDataSource() {
        p63 p63Var = this.rtmpDataSource;
        if (p63Var != null) {
            return p63Var;
        }
        try {
            p63 p63Var2 = (p63) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.rtmpDataSource = p63Var2;
            addListenersToDataSource(p63Var2);
        } catch (ClassNotFoundException unused) {
            Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            o7f.g("Error instantiating RTMP extension", e);
            return null;
        }
        p63 p63Var3 = this.rtmpDataSource;
        if (p63Var3 != null) {
            return p63Var3;
        }
        p63 p63Var4 = this.baseDataSource;
        this.rtmpDataSource = p63Var4;
        return p63Var4;
    }

    private p63 getStreamDataSource() {
        if (this.streamLoadOperation == null) {
            fe4 fe4Var = new fe4();
            this.streamLoadOperation = fe4Var;
            addListenersToDataSource(fe4Var);
        }
        return this.streamLoadOperation;
    }

    private void maybeAddListenerToDataSource(p63 p63Var, m9f m9fVar) {
        if (p63Var != null) {
            p63Var.addTransferListener(m9fVar);
        }
    }

    @Override // p63
    public void addTransferListener(m9f m9fVar) {
        this.baseDataSource.addTransferListener(m9fVar);
        this.transferListeners.add(m9fVar);
        maybeAddListenerToDataSource(this.fileDataSource, m9fVar);
        maybeAddListenerToDataSource(this.assetDataSource, m9fVar);
        maybeAddListenerToDataSource(this.contentDataSource, m9fVar);
        maybeAddListenerToDataSource(this.rtmpDataSource, m9fVar);
        maybeAddListenerToDataSource(this.dataSchemeDataSource, m9fVar);
        maybeAddListenerToDataSource(this.rawResourceDataSource, m9fVar);
    }

    @Override // p63
    public void close() {
        p63 p63Var = this.dataSource;
        if (p63Var != null) {
            try {
                p63Var.close();
            } finally {
                this.dataSource = null;
            }
        }
    }

    @Override // p63
    public Map<String, List<String>> getResponseHeaders() {
        p63 p63Var = this.dataSource;
        return p63Var == null ? Collections.EMPTY_MAP : p63Var.getResponseHeaders();
    }

    @Override // p63
    public Uri getUri() {
        p63 p63Var = this.dataSource;
        if (p63Var == null) {
            return null;
        }
        return p63Var.getUri();
    }

    @Override // p63
    public long open(v63 v63Var) {
        p63 fileDataSource;
        d7i.q(this.dataSource == null);
        Uri uri = v63Var.a;
        if ("mtproto".equals(uri.getScheme())) {
            uri = this.mtprotoUris.get(Long.parseLong(v63Var.a.toString().substring(8)));
            u63 a = v63Var.a();
            a.a = uri;
            v63Var = a.a();
        }
        String scheme = uri.getScheme();
        String str = ojf.a;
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
        return fileDataSource.open(v63Var);
    }

    @Override // h63
    public int read(byte[] bArr, int i, int i2) {
        p63 p63Var = this.dataSource;
        p63Var.getClass();
        return p63Var.read(bArr, i, i2);
    }

    public ExtendedDefaultDataSource(Context context, String str, int i, int i2, boolean z) {
        this(context, new mb3(str, i, i2, z, new nf3((byte) 15)), (LongSparseArray<Uri>) null);
    }

    public ExtendedDefaultDataSource(Context context, String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @Deprecated
    public ExtendedDefaultDataSource(Context context, m9f m9fVar, p63 p63Var, LongSparseArray<Uri> longSparseArray) {
        this(context, p63Var, longSparseArray);
        if (m9fVar != null) {
            this.transferListeners.add(m9fVar);
            p63Var.addTransferListener(m9fVar);
        }
    }
}
