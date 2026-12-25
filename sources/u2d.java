// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class u2d {
    public static ipd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ipd h = ipd.h(null, rootWindowInsets);
        fpd fpdVar = h.a;
        fpdVar.r(h);
        fpdVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
