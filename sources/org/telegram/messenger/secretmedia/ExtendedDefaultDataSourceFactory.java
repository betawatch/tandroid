package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSourceFactory implements f93 {
    private final f93 baseDataSourceFactory;
    private final Context context;
    private final yxe listener;
    private final LongSparseArray<Uri> mtprotoUris;

    public ExtendedDefaultDataSourceFactory(Context context, yxe yxeVar, f93 f93Var) {
        this.mtprotoUris = new LongSparseArray<>();
        this.context = context.getApplicationContext();
        this.listener = yxeVar;
        this.baseDataSourceFactory = f93Var;
    }

    @Override // f93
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
    public ExtendedDefaultDataSourceFactory(Context context, String str, yxe yxeVar) {
        this(context, yxeVar, r0);
        sm4 sm4Var = new sm4((byte) 6);
        sm4Var.e = str;
        sm4Var.d = yxeVar;
        sm4Var.b = true;
    }

    public ExtendedDefaultDataSourceFactory(Context context, String str) {
        this(context, str, (yxe) null);
    }
}
