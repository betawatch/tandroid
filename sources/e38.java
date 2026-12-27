// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e38 extends m38 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // m38
    public final void b(j61 j61Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) j61Var.c;
        if (i >= 34) {
            t28.d(builder, t28.b(u28.a(t28.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            t28.d(builder, t28.b(t28.a(), this.e, this.f));
        }
    }
}
