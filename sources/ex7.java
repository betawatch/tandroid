// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ex7 extends tx7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // tx7
    public final void b(w41 w41Var) {
        Notification.Builder builder = (Notification.Builder) w41Var.c;
        Context context = (Context) w41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                dx7.a(bigContentTitle, e4f.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                cx7.a(bigContentTitle, e4f.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            dx7.c(bigContentTitle, false);
            dx7.b(bigContentTitle, null);
        }
    }

    @Override // tx7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
