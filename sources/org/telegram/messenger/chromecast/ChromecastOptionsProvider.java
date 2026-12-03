package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ChromecastOptionsProvider {
    public static final le1 a;

    static {
        ArrayList arrayList = new ArrayList();
        c66 c66Var = new c66();
        ArrayList arrayList2 = new ArrayList();
        je1 je1Var = le1.J;
        if (je1Var != null) {
            a = new le1("CC1AD845", arrayList, false, c66Var, true, je1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, le1.H, le1.I);
        } else {
            h7d.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<pid> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public le1 getCastOptions(Context context) {
        return a;
    }
}
