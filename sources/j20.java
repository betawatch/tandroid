// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j20 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ k20 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j20(k20 k20Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = k20Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.p();
    }
}
