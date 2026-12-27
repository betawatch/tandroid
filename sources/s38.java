// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s38 extends a48 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // a48
    public final void b(k61 k61Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) k61Var.c;
        if (i >= 34) {
            h38.d(builder, h38.b(i38.a(h38.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            h38.d(builder, h38.b(h38.a(), this.e, this.f));
        }
    }
}
