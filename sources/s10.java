// default package

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
