// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bw7 extends qw7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // qw7
    public final void b(z41 z41Var) {
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        Context context = (Context) z41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                aw7.a(bigContentTitle, x0f.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                zv7.a(bigContentTitle, x0f.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            aw7.c(bigContentTitle, false);
            aw7.b(bigContentTitle, null);
        }
    }

    @Override // qw7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
