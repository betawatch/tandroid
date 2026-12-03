// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ls7 extends at7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // at7
    public final void b(p41 p41Var) {
        Notification.Builder builder = (Notification.Builder) p41Var.c;
        Context context = (Context) p41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                ks7.a(bigContentTitle, iwe.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                js7.a(bigContentTitle, iwe.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            ks7.c(bigContentTitle, false);
            ks7.b(bigContentTitle, null);
        }
    }

    @Override // at7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
