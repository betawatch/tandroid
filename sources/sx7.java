// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sx7 extends ay7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // ay7
    public final void b(i51 i51Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) i51Var.c;
        if (i >= 34) {
            hx7.d(builder, hx7.b(ix7.a(hx7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            hx7.d(builder, hx7.b(hx7.a(), this.e, this.f));
        }
    }
}
