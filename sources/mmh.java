// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class mmh {
    public static z77 a(View view) {
        if (view instanceof hc2) {
            return ((hc2) view).getMessageObject();
        }
        if (view instanceof wl1) {
            return ((wl1) view).getMessageObject();
        }
        return null;
    }

    public static z77 b(View view) {
        if (view instanceof hc2) {
            return ((hc2) view).getPrimaryMessageObject();
        }
        if (view instanceof wl1) {
            return ((wl1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        return (view instanceof hc2) || (view instanceof wl1);
    }

    public static boolean d(View view) {
        return view instanceof hc2 ? ((hc2) view).getCurrentMessagesGroup() == null : view instanceof wl1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof hc2) {
            ((hc2) view).setShowTopic(z);
        } else if (view instanceof wl1) {
            ((wl1) view).setShowTopic(z);
        }
    }
}
