// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class hve {
    public static void a() {
        SharedPreferences.Editor edit = zg7.e1().edit();
        for (hk5 hk5Var : hk5.values()) {
            edit.remove(hk5Var.a);
        }
        edit.apply();
    }
}
