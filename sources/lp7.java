// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lp7 extends aq7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // aq7
    public final void b(r31 r31Var) {
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        Context context = (Context) r31Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                kp7.a(bigContentTitle, gse.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                jp7.a(bigContentTitle, gse.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            kp7.c(bigContentTitle, false);
            kp7.b(bigContentTitle, null);
        }
    }

    @Override // aq7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
