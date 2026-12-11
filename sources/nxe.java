// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class nxe {
    public static void a() {
        SharedPreferences.Editor edit = li7.e1().edit();
        for (zl5 zl5Var : zl5.values()) {
            edit.remove(zl5Var.a);
        }
        edit.apply();
    }
}
