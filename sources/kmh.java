// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kmh {
    public static n57 a(View view) {
        if (view instanceof nb2) {
            return ((nb2) view).getMessageObject();
        }
        if (view instanceof pl1) {
            return ((pl1) view).getMessageObject();
        }
        return null;
    }

    public static n57 b(View view) {
        if (view instanceof nb2) {
            return ((nb2) view).getPrimaryMessageObject();
        }
        if (view instanceof pl1) {
            return ((pl1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof nb2) || (view instanceof pl1);
    }

    public static boolean d(View view) {
        return view instanceof nb2 ? ((nb2) view).getCurrentMessagesGroup() == null : view instanceof pl1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof nb2) {
            ((nb2) view).setShowTopic(z);
        } else if (view instanceof pl1) {
            ((pl1) view).setShowTopic(z);
        }
    }
}
