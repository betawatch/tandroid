package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final jg1 a;

    static {
        ArrayList arrayList = new ArrayList();
        af6 af6Var = new af6();
        ArrayList arrayList2 = new ArrayList();
        hg1 hg1Var = jg1.M;
        if (hg1Var != null) {
            a = new jg1("CC1AD845", arrayList, false, af6Var, true, hg1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, jg1.K, jg1.L);
        } else {
            j9f.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<rhf> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public jg1 getCastOptions(Context context) {
        return a;
    }
}
