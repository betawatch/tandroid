// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class op7 {
    public static Notification.BubbleMetadata a(pp7 pp7Var) {
        if (pp7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = pp7Var.a;
        IconCompat iconCompat = pp7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, gse.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((pp7Var.d & 1) != 0).setSuppressNotification((pp7Var.d & 2) != 0);
        int i = pp7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
