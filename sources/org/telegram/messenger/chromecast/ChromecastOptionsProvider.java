package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final ze1 a;

    static {
        ArrayList arrayList = new ArrayList();
        x86 x86Var = new x86();
        ArrayList arrayList2 = new ArrayList();
        xe1 xe1Var = ze1.J;
        if (xe1Var != null) {
            a = new ze1("CC1AD845", arrayList, false, x86Var, true, xe1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ze1.H, ze1.I);
        } else {
            bbd.f("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<bnd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ze1 getCastOptions(Context context) {
        return a;
    }
}
