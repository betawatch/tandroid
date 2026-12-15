// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class uze {
    public static void a() {
        SharedPreferences.Editor edit = lj7.e1().edit();
        for (wm5 wm5Var : wm5.values()) {
            edit.remove(wm5Var.a);
        }
        edit.apply();
    }
}
