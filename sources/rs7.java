// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rs7 extends zs7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // zs7
    public final void b(o41 o41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        if (i >= 34) {
            gs7.d(builder, gs7.b(hs7.a(gs7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            gs7.d(builder, gs7.b(gs7.a(), this.e, this.f));
        }
    }
}
