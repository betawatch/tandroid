// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j38 extends r38 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // r38
    public final void b(o61 o61Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) o61Var.c;
        if (i >= 34) {
            y28.d(builder, y28.b(z28.a(y28.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            y28.d(builder, y28.b(y28.a(), this.e, this.f));
        }
    }
}
