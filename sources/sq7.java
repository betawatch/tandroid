// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sq7 extends hr7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // hr7
    public final void b(r31 r31Var) {
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        Context context = (Context) r31Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                rq7.a(bigContentTitle, fue.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                qq7.a(bigContentTitle, fue.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            rq7.c(bigContentTitle, false);
            rq7.b(bigContentTitle, null);
        }
    }

    @Override // hr7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
