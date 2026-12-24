// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q38 extends f48 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // f48
    public final void b(q61 q61Var) {
        Notification.Builder builder = (Notification.Builder) q61Var.c;
        Context context = (Context) q61Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                p38.a(bigContentTitle, xdf.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                o38.a(bigContentTitle, xdf.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            p38.c(bigContentTitle, false);
            p38.b(bigContentTitle, null);
        }
    }

    @Override // f48
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
