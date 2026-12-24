// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
