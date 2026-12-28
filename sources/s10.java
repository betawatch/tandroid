// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ t10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s10(t10 t10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = t10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.q();
    }
}
