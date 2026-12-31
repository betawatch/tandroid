// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kt7 extends st7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // st7
    public final void b(w41 w41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) w41Var.c;
        if (i >= 34) {
            zs7.d(builder, zs7.b(at7.a(zs7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            zs7.d(builder, zs7.b(zs7.a(), this.e, this.f));
        }
    }
}
