// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class rke {
    public static fi7 a(View view) {
        if (view instanceof eg2) {
            return ((eg2) view).getMessageObject();
        }
        if (view instanceof fo1) {
            return ((fo1) view).getMessageObject();
        }
        return null;
    }

    public static fi7 b(View view) {
        if (view instanceof eg2) {
            return ((eg2) view).getPrimaryMessageObject();
        }
        if (view instanceof fo1) {
            return ((fo1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof eg2) || (view instanceof fo1);
    }

    public static boolean d(View view) {
        return view instanceof eg2 ? ((eg2) view).getCurrentMessagesGroup() == null : view instanceof fo1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof eg2) {
            ((eg2) view).setShowTopic(z);
        } else if (view instanceof fo1) {
            ((fo1) view).setShowTopic(z);
        }
    }
}
