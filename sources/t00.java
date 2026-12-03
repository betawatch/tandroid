// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class t00 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ u00 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t00(u00 u00Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = u00Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.o();
    }
}
