// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class gve {
    public static void a() {
        SharedPreferences.Editor edit = ah7.e1().edit();
        for (ik5 ik5Var : ik5.values()) {
            edit.remove(ik5Var.a);
        }
        edit.apply();
    }
}
