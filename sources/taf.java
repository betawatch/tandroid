// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class taf {
    public static void a() {
        SharedPreferences.Editor edit = ep7.e1().edit();
        for (rr5 rr5Var : rr5.values()) {
            edit.remove(rr5Var.a);
        }
        edit.apply();
    }
}
