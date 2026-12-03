// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class gve {
    public static void a() {
        SharedPreferences.Editor edit = ah7.e1().edit();
        for (ik5 ik5Var : ik5.values()) {
            edit.remove(ik5Var.a);
        }
        edit.apply();
    }
}
