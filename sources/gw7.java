// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gw7 extends ow7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // ow7
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            vv7.d(builder, vv7.b(wv7.a(vv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            vv7.d(builder, vv7.b(vv7.a(), this.e, this.f));
        }
    }
}
