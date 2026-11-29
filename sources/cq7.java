// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cq7 extends kq7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // kq7
    public final void b(q41 q41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) q41Var.c;
        if (i >= 34) {
            rp7.d(builder, rp7.b(sp7.a(rp7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            rp7.d(builder, rp7.b(rp7.a(), this.e, this.f));
        }
    }
}
