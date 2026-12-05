// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bu7 {
    public static Notification.BubbleMetadata a(cu7 cu7Var) {
        if (cu7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = cu7Var.a;
        IconCompat iconCompat = cu7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, zxe.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((cu7Var.d & 1) != 0).setSuppressNotification((cu7Var.d & 2) != 0);
        int i = cu7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
