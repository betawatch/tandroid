// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class hae {
    public static fc7 a(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getMessageObject();
        }
        if (view instanceof im1) {
            return ((im1) view).getMessageObject();
        }
        return null;
    }

    public static fc7 b(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getPrimaryMessageObject();
        }
        if (view instanceof im1) {
            return ((im1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof yd2) || (view instanceof im1);
    }

    public static boolean d(View view) {
        return view instanceof yd2 ? ((yd2) view).getCurrentMessagesGroup() == null : view instanceof im1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof yd2) {
            ((yd2) view).setShowTopic(z);
        } else if (view instanceof im1) {
            ((im1) view).setShowTopic(z);
        }
    }
}
