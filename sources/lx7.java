// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lx7 extends ay7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // ay7
    public final void b(i51 i51Var) {
        Notification.Builder builder = (Notification.Builder) i51Var.c;
        Context context = (Context) i51Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                kx7.a(bigContentTitle, mrh.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                jx7.a(bigContentTitle, mrh.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            kx7.c(bigContentTitle, false);
            kx7.b(bigContentTitle, null);
        }
    }

    @Override // ay7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
