// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ d10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c10(d10 d10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = d10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.o();
    }
}
