// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class nwg {
    public static void a() {
        SharedPreferences.Editor edit = kq7.g1().edit();
        for (ps5 ps5Var : ps5.values()) {
            edit.remove(ps5Var.a);
        }
        edit.apply();
    }
}
