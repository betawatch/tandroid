// default package

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qq7 extends fr7 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // fr7
    public final void b(q41 q41Var) {
        Notification.Builder builder = (Notification.Builder) q41Var.c;
        Context context = (Context) q41Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                pq7.a(bigContentTitle, t0i.a(iconCompat, context));
            } else if (iconCompat.i() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(this.e.f());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                oq7.a(bigContentTitle, t0i.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            pq7.c(bigContentTitle, false);
            pq7.b(bigContentTitle, null);
        }
    }

    @Override // fr7
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
