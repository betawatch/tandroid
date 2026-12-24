// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class hx7 {
    public static Notification.BubbleMetadata a(ix7 ix7Var) {
        if (ix7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = ix7Var.a;
        IconCompat iconCompat = ix7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, d4f.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((ix7Var.d & 1) != 0).setSuppressNotification((ix7Var.d & 2) != 0);
        int i = ix7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
