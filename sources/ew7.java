// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ew7 {
    public static Notification.BubbleMetadata a(fw7 fw7Var) {
        if (fw7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = fw7Var.a;
        IconCompat iconCompat = fw7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, x0f.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((fw7Var.d & 1) != 0).setSuppressNotification((fw7Var.d & 2) != 0);
        int i = fw7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
