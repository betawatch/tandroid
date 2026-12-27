package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final kg1 a;

    static {
        ArrayList arrayList = new ArrayList();
        cf6 cf6Var = new cf6();
        ArrayList arrayList2 = new ArrayList();
        ig1 ig1Var = kg1.M;
        if (ig1Var != null) {
            a = new kg1("CC1AD845", arrayList, false, cf6Var, true, ig1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, kg1.K, kg1.L);
        } else {
            yaf.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<gjf> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public kg1 getCastOptions(Context context) {
        return a;
    }
}
