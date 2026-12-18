// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c28 extends r28 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // r28
    public final void b(q51 q51Var) {
        Notification.Builder builder = (Notification.Builder) q51Var.c;
        Context context = (Context) q51Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                b28.a(bigContentTitle, kbf.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                a28.a(bigContentTitle, kbf.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            b28.c(bigContentTitle, false);
            b28.b(bigContentTitle, null);
        }
    }

    @Override // r28
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
