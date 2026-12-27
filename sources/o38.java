// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class o38 {
    public static Notification.BubbleMetadata a(p38 p38Var) {
        if (p38Var == null) {
            return null;
        }
        PendingIntent pendingIntent = p38Var.a;
        IconCompat iconCompat = p38Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, gxg.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((p38Var.d & 1) != 0).setSuppressNotification((p38Var.d & 2) != 0);
        int i = p38Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
