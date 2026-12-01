// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ur7 extends js7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // js7
    public final void b(c41 c41Var) {
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        Context context = (Context) c41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                tr7.a(bigContentTitle, kve.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                sr7.a(bigContentTitle, kve.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            tr7.c(bigContentTitle, false);
            tr7.b(bigContentTitle, null);
        }
    }

    @Override // js7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
