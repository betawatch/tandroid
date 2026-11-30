// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class dte {
    public static void a() {
        SharedPreferences.Editor edit = ef7.e1().edit();
        for (pi5 pi5Var : pi5.values()) {
            edit.remove(pi5Var.a);
        }
        edit.apply();
    }
}
