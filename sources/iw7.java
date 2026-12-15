// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iw7 extends qw7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // qw7
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            xv7.d(builder, xv7.b(yv7.a(xv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            xv7.d(builder, xv7.b(xv7.a(), this.e, this.f));
        }
    }
}
