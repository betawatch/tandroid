// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cs7 extends ks7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // ks7
    public final void b(c41 c41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        if (i >= 34) {
            rr7.d(builder, rr7.b(sr7.a(rr7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            rr7.d(builder, rr7.b(rr7.a(), this.e, this.f));
        }
    }
}
