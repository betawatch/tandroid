package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSourceFactory implements r73 {
    private final r73 baseDataSourceFactory;
    private final Context context;
    private final l9f listener;
    private final LongSparseArray<Uri> mtprotoUris;

    public ExtendedDefaultDataSourceFactory(Context context, l9f l9fVar, r73 r73Var) {
        this.mtprotoUris = new LongSparseArray<>();
        this.context = context.getApplicationContext();
        this.listener = l9fVar;
        this.baseDataSourceFactory = r73Var;
    }

    @Override // r73
    public ExtendedDefaultDataSource createDataSource() {
        return new ExtendedDefaultDataSource(this.context, this.listener, this.baseDataSourceFactory.createDataSource(), this.mtprotoUris);
    }

    public void putDocumentUri(long j, Uri uri) {
        this.mtprotoUris.put(j, uri);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExtendedDefaultDataSourceFactory(Context context, String str, l9f l9fVar) {
        this(context, l9fVar, r0);
        gk4 gk4Var = new gk4((byte) 6);
        gk4Var.e = str;
        gk4Var.d = l9fVar;
        gk4Var.b = true;
    }

    public ExtendedDefaultDataSourceFactory(Context context, String str) {
        this(context, str, (l9f) null);
    }
}
