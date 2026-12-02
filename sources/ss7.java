// default package

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ss7 extends at7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override // at7
    public final void b(o41 o41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        if (i >= 34) {
            hs7.d(builder, hs7.b(is7.a(hs7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            hs7.d(builder, hs7.b(hs7.a(), this.e, this.f));
        }
    }
}
