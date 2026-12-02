package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSourceFactory implements e93 {
    private final e93 baseDataSourceFactory;
    private final Context context;
    private final t8c listener;
    private final LongSparseArray<Uri> mtprotoUris;

    public ExtendedDefaultDataSourceFactory(Context context, t8c t8cVar, e93 e93Var) {
        this.mtprotoUris = new LongSparseArray<>();
        this.context = context.getApplicationContext();
        this.listener = t8cVar;
        this.baseDataSourceFactory = e93Var;
    }

    @Override // e93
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
    public ExtendedDefaultDataSourceFactory(Context context, String str, t8c t8cVar) {
        this(context, t8cVar, r0);
        qk4 qk4Var = new qk4((byte) 5);
        qk4Var.d = str;
        qk4Var.c = t8cVar;
        qk4Var.a = true;
    }

    public ExtendedDefaultDataSourceFactory(Context context, String str) {
        this(context, str, (t8c) null);
    }
}
