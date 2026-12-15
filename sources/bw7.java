// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class bw7 {
    public static Notification.BubbleMetadata a(cw7 cw7Var) {
        if (cw7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = cw7Var.a;
        IconCompat iconCompat = cw7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, t0f.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((cw7Var.d & 1) != 0).setSuppressNotification((cw7Var.d & 2) != 0);
        int i = cw7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
