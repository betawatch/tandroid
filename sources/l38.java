// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l38 extends a48 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // a48
    public final void b(k61 k61Var) {
        Notification.Builder builder = (Notification.Builder) k61Var.c;
        Context context = (Context) k61Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                k38.a(bigContentTitle, gxg.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                j38.a(bigContentTitle, gxg.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            k38.c(bigContentTitle, false);
            k38.b(bigContentTitle, null);
        }
    }

    @Override // a48
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
