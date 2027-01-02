package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final he1 a;

    static {
        ArrayList arrayList = new ArrayList();
        o36 o36Var = new o36();
        ArrayList arrayList2 = new ArrayList();
        fe1 fe1Var = he1.M;
        if (fe1Var != null) {
            a = new he1("CC1AD845", arrayList, false, o36Var, true, fe1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, he1.K, he1.L);
        } else {
            tag.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<qkg> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public he1 getCastOptions(Context context) {
        return a;
    }
}
