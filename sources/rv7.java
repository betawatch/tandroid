// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rv7 extends zv7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // zv7
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            gv7.d(builder, gv7.b(hv7.a(gv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            gv7.d(builder, gv7.b(gv7.a(), this.e, this.f));
        }
    }
}
