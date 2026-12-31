// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class gt7 {
    public static Notification.BubbleMetadata a(ht7 ht7Var) {
        if (ht7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = ht7Var.a;
        IconCompat iconCompat = ht7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, m0i.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((ht7Var.d & 1) != 0).setSuppressNotification((ht7Var.d & 2) != 0);
        int i = ht7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
