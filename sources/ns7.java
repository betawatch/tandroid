// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ns7 {
    public static Notification.BubbleMetadata a(os7 os7Var) {
        if (os7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = os7Var.a;
        IconCompat iconCompat = os7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, iwe.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((os7Var.d & 1) != 0).setSuppressNotification((os7Var.d & 2) != 0);
        int i = os7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
