package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final me1 a;

    static {
        ArrayList arrayList = new ArrayList();
        c46 c46Var = new c46();
        ArrayList arrayList2 = new ArrayList();
        ke1 ke1Var = me1.J;
        if (ke1Var != null) {
            a = new me1("CC1AD845", arrayList, false, c46Var, true, ke1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, me1.H, me1.I);
        } else {
            w3d.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<gfd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public me1 getCastOptions(Context context) {
        return a;
    }
}
