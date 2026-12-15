package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final ze1 a;

    static {
        ArrayList arrayList = new ArrayList();
        v86 v86Var = new v86();
        ArrayList arrayList2 = new ArrayList();
        xe1 xe1Var = ze1.J;
        if (xe1Var != null) {
            a = new ze1("CC1AD845", arrayList, false, v86Var, true, xe1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ze1.H, ze1.I);
        } else {
            zad.f("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<zmd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ze1 getCastOptions(Context context) {
        return a;
    }
}
