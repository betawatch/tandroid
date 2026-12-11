// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class bv7 {
    public static Notification.BubbleMetadata a(cv7 cv7Var) {
        if (cv7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = cv7Var.a;
        IconCompat iconCompat = cv7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, pye.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((cv7Var.d & 1) != 0).setSuppressNotification((cv7Var.d & 2) != 0);
        int i = cv7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
