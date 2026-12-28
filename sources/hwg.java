// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class hwg {
    public static xa7 a(View view) {
        if (view instanceof od2) {
            return ((od2) view).getMessageObject();
        }
        if (view instanceof om1) {
            return ((om1) view).getMessageObject();
        }
        return null;
    }

    public static xa7 b(View view) {
        if (view instanceof od2) {
            return ((od2) view).getPrimaryMessageObject();
        }
        if (view instanceof om1) {
            return ((om1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof od2) || (view instanceof om1);
    }

    public static boolean d(View view) {
        return view instanceof od2 ? ((od2) view).getCurrentMessagesGroup() == null : view instanceof om1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof od2) {
            ((od2) view).setShowTopic(z);
        } else if (view instanceof om1) {
            ((om1) view).setShowTopic(z);
        }
    }
}
