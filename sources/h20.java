// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
