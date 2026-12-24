// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class gdf {
    public static void a() {
        SharedPreferences.Editor edit = pq7.f1().edit();
        for (ys5 ys5Var : ys5.values()) {
            edit.remove(ys5Var.a);
        }
        edit.apply();
    }
}
