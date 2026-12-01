package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final zd1 a;

    static {
        ArrayList arrayList = new ArrayList();
        i56 i56Var = new i56();
        ArrayList arrayList2 = new ArrayList();
        xd1 xd1Var = zd1.J;
        if (xd1Var != null) {
            a = new zd1("CC1AD845", arrayList, false, i56Var, true, xd1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, zd1.H, zd1.I);
        } else {
            s5d.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<phd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public zd1 getCastOptions(Context context) {
        return a;
    }
}
