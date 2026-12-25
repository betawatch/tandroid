// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c38 extends r38 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // r38
    public final void b(o61 o61Var) {
        Notification.Builder builder = (Notification.Builder) o61Var.c;
        Context context = (Context) o61Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                b38.a(bigContentTitle, rcf.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                a38.a(bigContentTitle, rcf.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            b38.c(bigContentTitle, false);
            b38.b(bigContentTitle, null);
        }
    }

    @Override // r38
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
