// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class sre {
    public static void a() {
        SharedPreferences.Editor edit = ye7.f1().edit();
        for (gi5 gi5Var : gi5.values()) {
            edit.remove(gi5Var.a);
        }
        edit.apply();
    }
}
