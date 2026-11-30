package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final nd1 a;

    static {
        ArrayList arrayList = new ArrayList();
        h36 h36Var = new h36();
        ArrayList arrayList2 = new ArrayList();
        ld1 ld1Var = nd1.J;
        if (ld1Var != null) {
            a = new nd1("CC1AD845", arrayList, false, h36Var, true, ld1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, nd1.H, nd1.I);
        } else {
            m6d.h("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<ued> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public nd1 getCastOptions(Context context) {
        return a;
    }
}
