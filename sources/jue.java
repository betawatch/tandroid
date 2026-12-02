// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
