// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class gve {
    public static void a() {
        SharedPreferences.Editor edit = yg7.e1().edit();
        for (gk5 gk5Var : gk5.values()) {
            edit.remove(gk5Var.a);
        }
        edit.apply();
    }
}
