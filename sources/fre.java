// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class fre {
    public static void a() {
        SharedPreferences.Editor edit = ce7.e1().edit();
        for (lh5 lh5Var : lh5.values()) {
            edit.remove(lh5Var.a);
        }
        edit.apply();
    }
}
