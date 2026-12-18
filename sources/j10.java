// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j10 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ k10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j10(k10 k10Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = k10Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.o();
    }
}
