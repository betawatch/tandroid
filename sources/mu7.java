// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mu7 extends uu7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // uu7
    public final void b(u41 u41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) u41Var.c;
        if (i >= 34) {
            bu7.d(builder, bu7.b(cu7.a(bu7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            bu7.d(builder, bu7.b(bu7.a(), this.e, this.f));
        }
    }
}
