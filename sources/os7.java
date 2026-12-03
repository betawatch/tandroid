// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class os7 {
    public static Notification.BubbleMetadata a(ps7 ps7Var) {
        if (ps7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = ps7Var.a;
        IconCompat iconCompat = ps7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, iwe.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((ps7Var.d & 1) != 0).setSuppressNotification((ps7Var.d & 2) != 0);
        int i = ps7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
