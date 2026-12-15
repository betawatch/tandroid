// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fw7 extends nw7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // nw7
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            uv7.d(builder, uv7.b(vv7.a(uv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            uv7.d(builder, uv7.b(uv7.a(), this.e, this.f));
        }
    }
}
