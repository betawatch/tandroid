// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sp7 extends aq7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // aq7
    public final void b(r31 r31Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        if (i >= 34) {
            hp7.d(builder, hp7.b(ip7.a(hp7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            hp7.d(builder, hp7.b(hp7.a(), this.e, this.f));
        }
    }
}
