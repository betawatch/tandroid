// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class jic {
    public final int a;

    public jic() {
        int i = kic.K;
        kic.K = i + 1;
        this.a = i;
    }

    public static void h(jic jicVar) {
        if (kic.M == null) {
            kic.M = new HashMap();
        }
        if (kic.L == null) {
            kic.L = new LongSparseArray();
        }
        Class<?> cls = jicVar.getClass();
        if (kic.M.containsKey(cls)) {
            return;
        }
        kic.M.put(cls, jicVar);
        kic.L.put(jicVar.a, jicVar);
    }

    public boolean c(kic kicVar, kic kicVar2) {
        return kicVar.K(kicVar2);
    }

    public View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        o5 o5Var = new o5(i, cybVar, context);
        o5Var.setLayoutParams(l3f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(kic kicVar, kic kicVar2) {
        return kicVar.L(kicVar2);
    }

    public boolean f() {
        return !(this instanceof ws9);
    }

    public boolean g() {
        return this instanceof j32;
    }

    public void a(gg9 gg9Var, View view, kic kicVar) {
    }

    public void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
    }
}
