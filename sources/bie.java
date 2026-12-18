// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class bie {
    public static ug7 a(View view) {
        if (view instanceof bf2) {
            return ((bf2) view).getMessageObject();
        }
        if (view instanceof hn1) {
            return ((hn1) view).getMessageObject();
        }
        return null;
    }

    public static ug7 b(View view) {
        if (view instanceof bf2) {
            return ((bf2) view).getPrimaryMessageObject();
        }
        if (view instanceof hn1) {
            return ((hn1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof bf2) || (view instanceof hn1);
    }

    public static boolean d(View view) {
        return view instanceof bf2 ? ((bf2) view).getCurrentMessagesGroup() == null : view instanceof hn1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof bf2) {
            ((bf2) view).setShowTopic(z);
        } else if (view instanceof hn1) {
            ((hn1) view).setShowTopic(z);
        }
    }
}
