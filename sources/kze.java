// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class kze {
    public static void a() {
        SharedPreferences.Editor edit = ij7.e1().edit();
        for (um5 um5Var : um5.values()) {
            edit.remove(um5Var.a);
        }
        edit.apply();
    }
}
