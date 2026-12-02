// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
