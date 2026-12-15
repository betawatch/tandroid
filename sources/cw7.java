// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class cw7 {
    public static Notification.BubbleMetadata a(dw7 dw7Var) {
        if (dw7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = dw7Var.a;
        IconCompat iconCompat = dw7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, v0f.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((dw7Var.d & 1) != 0).setSuppressNotification((dw7Var.d & 2) != 0);
        int i = dw7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
