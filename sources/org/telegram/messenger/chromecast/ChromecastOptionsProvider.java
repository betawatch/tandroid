package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final we1 a;

    static {
        ArrayList arrayList = new ArrayList();
        y76 y76Var = new y76();
        ArrayList arrayList2 = new ArrayList();
        ue1 ue1Var = we1.J;
        if (ue1Var != null) {
            a = new we1("CC1AD845", arrayList, false, y76Var, true, ue1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, we1.H, we1.I);
        } else {
            c9d.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<cld> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public we1 getCastOptions(Context context) {
        return a;
    }
}
