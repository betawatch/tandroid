// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dt7 extends st7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // st7
    public final void b(w41 w41Var) {
        Notification.Builder builder = (Notification.Builder) w41Var.c;
        Context context = (Context) w41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                ct7.a(bigContentTitle, m0i.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bt7.a(bigContentTitle, m0i.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            ct7.c(bigContentTitle, false);
            ct7.b(bigContentTitle, null);
        }
    }

    @Override // st7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
