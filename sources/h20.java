// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h20 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ i20 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h20(i20 i20Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = i20Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.q();
    }
}
