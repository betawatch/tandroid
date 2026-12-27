// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class p2g {
    public static hh7 a(View view) {
        if (view instanceof vf2) {
            return ((vf2) view).getMessageObject();
        }
        if (view instanceof yn1) {
            return ((yn1) view).getMessageObject();
        }
        return null;
    }

    public static hh7 b(View view) {
        if (view instanceof vf2) {
            return ((vf2) view).getPrimaryMessageObject();
        }
        if (view instanceof yn1) {
            return ((yn1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof vf2) || (view instanceof yn1);
    }

    public static boolean d(View view) {
        return view instanceof vf2 ? ((vf2) view).getCurrentMessagesGroup() == null : view instanceof yn1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof vf2) {
            ((vf2) view).setShowTopic(z);
        } else if (view instanceof yn1) {
            ((yn1) view).setShowTopic(z);
        }
    }
}
