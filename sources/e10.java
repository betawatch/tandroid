// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class e10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ f10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(f10 f10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = f10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.o();
    }
}
