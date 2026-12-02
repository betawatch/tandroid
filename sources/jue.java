// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
