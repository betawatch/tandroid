// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class lje {
    public static qh7 a(View view) {
        if (view instanceof dg2) {
            return ((dg2) view).getMessageObject();
        }
        if (view instanceof do1) {
            return ((do1) view).getMessageObject();
        }
        return null;
    }

    public static qh7 b(View view) {
        if (view instanceof dg2) {
            return ((dg2) view).getPrimaryMessageObject();
        }
        if (view instanceof do1) {
            return ((do1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof dg2) || (view instanceof do1);
    }

    public static boolean d(View view) {
        return view instanceof dg2 ? ((dg2) view).getCurrentMessagesGroup() == null : view instanceof do1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof dg2) {
            ((dg2) view).setShowTopic(z);
        } else if (view instanceof do1) {
            ((do1) view).setShowTopic(z);
        }
    }
}
