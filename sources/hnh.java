// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class hnh {
    public static void a() {
        SharedPreferences.Editor edit = gj7.g1().edit();
        for (an5 an5Var : an5.values()) {
            edit.remove(an5Var.a);
        }
        edit.apply();
    }
}
