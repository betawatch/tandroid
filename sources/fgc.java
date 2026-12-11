// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class fgc {
    public final int a;

    public fgc() {
        int i = ggc.K;
        ggc.K = i + 1;
        this.a = i;
    }

    public static void h(fgc fgcVar) {
        if (ggc.M == null) {
            ggc.M = new HashMap();
        }
        if (ggc.L == null) {
            ggc.L = new LongSparseArray();
        }
        Class<?> cls = fgcVar.getClass();
        if (ggc.M.containsKey(cls)) {
            return;
        }
        ggc.M.put(cls, fgcVar);
        ggc.L.put(fgcVar.a, fgcVar);
    }

    public boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.J(ggcVar2);
    }

    public View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        o5 o5Var = new o5(i, ewbVar, context);
        o5Var.setLayoutParams(b1f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.K(ggcVar2);
    }

    public boolean f() {
        return !(this instanceof lr9);
    }

    public boolean g() {
        return this instanceof j32;
    }

    public void a(ye9 ye9Var, View view, ggc ggcVar) {
    }

    public void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
    }
}
