// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class jue {
    public static void a() {
        SharedPreferences.Editor edit = fg7.e1().edit();
        for (mj5 mj5Var : mj5.values()) {
            edit.remove(mj5Var.a);
        }
        edit.apply();
    }
}
