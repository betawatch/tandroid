// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class t38 {
    public static Notification.BubbleMetadata a(u38 u38Var) {
        if (u38Var == null) {
            return null;
        }
        PendingIntent pendingIntent = u38Var.a;
        IconCompat iconCompat = u38Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, xdf.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((u38Var.d & 1) != 0).setSuppressNotification((u38Var.d & 2) != 0);
        int i = u38Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
