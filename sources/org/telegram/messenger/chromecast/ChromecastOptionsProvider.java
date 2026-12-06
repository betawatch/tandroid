package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final re1 a;

    static {
        ArrayList arrayList = new ArrayList();
        r66 r66Var = new r66();
        ArrayList arrayList2 = new ArrayList();
        pe1 pe1Var = re1.J;
        if (pe1Var != null) {
            a = new re1("CC1AD845", arrayList, false, r66Var, true, pe1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, re1.H, re1.I);
        } else {
            i8d.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<jkd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public re1 getCastOptions(Context context) {
        return a;
    }
}
