// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class f38 {
    public static Notification.BubbleMetadata a(g38 g38Var) {
        if (g38Var == null) {
            return null;
        }
        PendingIntent pendingIntent = g38Var.a;
        IconCompat iconCompat = g38Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, rcf.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((g38Var.d & 1) != 0).setSuppressNotification((g38Var.d & 2) != 0);
        int i = g38Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
