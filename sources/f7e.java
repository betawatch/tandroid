// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class f7e {
    public static db7 a(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getMessageObject();
        }
        if (view instanceof lm1) {
            return ((lm1) view).getMessageObject();
        }
        return null;
    }

    public static db7 b(View view) {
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
