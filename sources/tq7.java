// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tq7 {
    public static Notification.BubbleMetadata a(uq7 uq7Var) {
        if (uq7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = uq7Var.a;
        IconCompat iconCompat = uq7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, t0i.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((uq7Var.d & 1) != 0).setSuppressNotification((uq7Var.d & 2) != 0);
        int i = uq7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
