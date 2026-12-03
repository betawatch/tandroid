// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ls7 extends at7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // at7
    public final void b(o41 o41Var) {
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        Context context = (Context) o41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                ks7.a(bigContentTitle, jwe.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                js7.a(bigContentTitle, jwe.a(iconCompat2, context));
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
