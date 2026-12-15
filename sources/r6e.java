// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class r6e {
    public static xa7 a(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getMessageObject();
        }
        if (view instanceof lm1) {
            return ((lm1) view).getMessageObject();
        }
        return null;
    }

    public static xa7 b(View view) {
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
