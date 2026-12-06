// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class bxe {
    public static void a() {
        SharedPreferences.Editor edit = qh7.e1().edit();
        for (wk5 wk5Var : wk5.values()) {
            edit.remove(wk5Var.a);
        }
        edit.apply();
    }
}
