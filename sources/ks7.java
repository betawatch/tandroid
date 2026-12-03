// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ks7 extends zs7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // zs7
    public final void b(o41 o41Var) {
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        Context context = (Context) o41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                js7.a(bigContentTitle, iwe.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                is7.a(bigContentTitle, iwe.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            js7.c(bigContentTitle, false);
            js7.b(bigContentTitle, null);
        }
    }

    @Override // zs7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
