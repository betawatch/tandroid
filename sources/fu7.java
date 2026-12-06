// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fu7 extends uu7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // uu7
    public final void b(u41 u41Var) {
        Notification.Builder builder = (Notification.Builder) u41Var.c;
        Context context = (Context) u41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                eu7.a(bigContentTitle, dye.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                du7.a(bigContentTitle, dye.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            eu7.c(bigContentTitle, false);
            eu7.b(bigContentTitle, null);
        }
    }

    @Override // uu7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
