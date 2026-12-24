// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class b3f {
    public static void a() {
        SharedPreferences.Editor edit = pk7.e1().edit();
        for (kn5 kn5Var : kn5.values()) {
            edit.remove(kn5Var.a);
        }
        edit.apply();
    }
}
