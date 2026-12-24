// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lx7 extends tx7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // tx7
    public final void b(w41 w41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) w41Var.c;
        if (i >= 34) {
            ax7.d(builder, ax7.b(bx7.a(ax7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            ax7.d(builder, ax7.b(ax7.a(), this.e, this.f));
        }
    }
}
