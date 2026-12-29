// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ox7 {
    public static Notification.BubbleMetadata a(px7 px7Var) {
        if (px7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = px7Var.a;
        IconCompat iconCompat = px7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, mrh.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((px7Var.d & 1) != 0).setSuppressNotification((px7Var.d & 2) != 0);
        int i = px7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
