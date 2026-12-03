// default package

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class os7 {
    public static Notification.BubbleMetadata a(ps7 ps7Var) {
        if (ps7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = ps7Var.a;
        IconCompat iconCompat = ps7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, jwe.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((ps7Var.d & 1) != 0).setSuppressNotification((ps7Var.d & 2) != 0);
        int i = ps7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
