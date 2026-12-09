// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class mv7 {
    public static Notification.BubbleMetadata a(ov7 ov7Var) {
        PendingIntent pendingIntent;
        if (ov7Var == null || (pendingIntent = ov7Var.a) == null) {
            return null;
        }
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder();
        IconCompat iconCompat = ov7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder suppressNotification = builder.setIcon(yye.a(iconCompat, null)).setIntent(pendingIntent).setDeleteIntent(null).setAutoExpandBubble((ov7Var.d & 1) != 0).setSuppressNotification((ov7Var.d & 2) != 0);
        int i = ov7Var.c;
        if (i != 0) {
            suppressNotification.setDesiredHeight(i);
        }
        return suppressNotification.build();
    }
}
