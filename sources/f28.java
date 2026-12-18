// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class f28 {
    public static Notification.BubbleMetadata a(g28 g28Var) {
        if (g28Var == null) {
            return null;
        }
        PendingIntent pendingIntent = g28Var.a;
        IconCompat iconCompat = g28Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, kbf.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((g28Var.d & 1) != 0).setSuppressNotification((g28Var.d & 2) != 0);
        int i = g28Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
