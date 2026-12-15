// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class d7e {
    public static bb7 a(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getMessageObject();
        }
        if (view instanceof lm1) {
            return ((lm1) view).getMessageObject();
        }
        return null;
    }

    public static bb7 b(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getPrimaryMessageObject();
        }
        if (view instanceof lm1) {
            return ((lm1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof yd2) || (view instanceof lm1);
    }

    public static boolean d(View view) {
        return view instanceof yd2 ? ((yd2) view).getCurrentMessagesGroup() == null : view instanceof lm1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof yd2) {
            ((yd2) view).setShowTopic(z);
        } else if (view instanceof lm1) {
            ((lm1) view).setShowTopic(z);
        }
    }
}
