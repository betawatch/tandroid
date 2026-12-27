// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class dvg {
    public static void a() {
        SharedPreferences.Editor edit = wp7.g1().edit();
        for (ns5 ns5Var : ns5.values()) {
            edit.remove(ns5Var.a);
        }
        edit.apply();
    }
}
