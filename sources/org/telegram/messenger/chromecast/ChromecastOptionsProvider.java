package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final ze1 a;

    static {
        ArrayList arrayList = new ArrayList();
        u86 u86Var = new u86();
        ArrayList arrayList2 = new ArrayList();
        xe1 xe1Var = ze1.J;
        if (xe1Var != null) {
            a = new ze1("CC1AD845", arrayList, false, u86Var, true, xe1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ze1.H, ze1.I);
        } else {
            xad.f("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<xmd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ze1 getCastOptions(Context context) {
        return a;
    }
}
