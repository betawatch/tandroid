// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class a38 {
    public static Notification.BubbleMetadata a(b38 b38Var) {
        if (b38Var == null) {
            return null;
        }
        PendingIntent pendingIntent = b38Var.a;
        IconCompat iconCompat = b38Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, svg.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((b38Var.d & 1) != 0).setSuppressNotification((b38Var.d & 2) != 0);
        int i = b38Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
