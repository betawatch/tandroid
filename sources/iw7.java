// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class iw7 {
    public static Notification.BubbleMetadata a(jw7 jw7Var) {
        if (jw7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = jw7Var.a;
        IconCompat iconCompat = jw7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, wnh.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((jw7Var.d & 1) != 0).setSuppressNotification((jw7Var.d & 2) != 0);
        int i = jw7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
