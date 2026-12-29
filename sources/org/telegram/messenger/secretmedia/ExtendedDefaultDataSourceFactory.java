package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSourceFactory implements g93 {
    private final g93 baseDataSourceFactory;
    private final Context context;
    private final b1f listener;
    private final LongSparseArray<Uri> mtprotoUris;

    public ExtendedDefaultDataSourceFactory(Context context, b1f b1fVar, g93 g93Var) {
        this.mtprotoUris = new LongSparseArray<>();
        this.context = context.getApplicationContext();
        this.listener = b1fVar;
        this.baseDataSourceFactory = g93Var;
    }

    @Override // g93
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
    public ExtendedDefaultDataSourceFactory(Context context, String str, b1f b1fVar) {
        this(context, b1fVar, r0);
        tm4 tm4Var = new tm4((byte) 6);
        tm4Var.e = str;
        tm4Var.d = b1fVar;
        tm4Var.b = true;
    }

    public ExtendedDefaultDataSourceFactory(Context context, String str) {
        this(context, str, (b1f) null);
    }
}
