package org.telegram.messenger.secretmedia;

import android.content.Context;
import android.net.Uri;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ExtendedDefaultDataSourceFactory implements n63 {
    private final n63 baseDataSourceFactory;
    private final Context context;
    private final m9f listener;
    private final LongSparseArray<Uri> mtprotoUris;

    public ExtendedDefaultDataSourceFactory(Context context, m9f m9fVar, n63 n63Var) {
        this.mtprotoUris = new LongSparseArray<>();
        this.context = context.getApplicationContext();
        this.listener = m9fVar;
        this.baseDataSourceFactory = n63Var;
    }

    @Override // n63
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
    public ExtendedDefaultDataSourceFactory(Context context, String str, m9f m9fVar) {
        this(context, m9fVar, r0);
        mi4 mi4Var = new mi4((byte) 7);
        mi4Var.e = str;
        mi4Var.d = m9fVar;
        mi4Var.b = true;
    }

    public ExtendedDefaultDataSourceFactory(Context context, String str) {
        this(context, str, (m9f) null);
    }
}
