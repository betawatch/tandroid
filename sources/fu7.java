// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fu7 extends nu7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // nu7
    public final void b(p41 p41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) p41Var.c;
        if (i >= 34) {
            ut7.d(builder, ut7.b(vt7.a(ut7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            ut7.d(builder, ut7.b(ut7.a(), this.e, this.f));
        }
    }
}
