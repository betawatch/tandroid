// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class aec {
    public final int a;

    public aec() {
        int i = bec.K;
        bec.K = i + 1;
        this.a = i;
    }

    public static void h(aec aecVar) {
        if (bec.M == null) {
            bec.M = new HashMap();
        }
        if (bec.L == null) {
            bec.L = new LongSparseArray();
        }
        Class<?> cls = aecVar.getClass();
        if (bec.M.containsKey(cls)) {
            return;
        }
        bec.M.put(cls, aecVar);
        bec.L.put(aecVar.a, aecVar);
    }

    public boolean c(bec becVar, bec becVar2) {
        return becVar.J(becVar2);
    }

    public View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        o5 o5Var = new o5(i, rtbVar, context);
        o5Var.setLayoutParams(sye.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(bec becVar, bec becVar2) {
        return becVar.K(becVar2);
    }

    public boolean f() {
        return !(this instanceof hp9);
    }

    public boolean g() {
        return this instanceof e32;
    }

    public void a(lc9 lc9Var, View view, bec becVar) {
    }

    public void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
    }
}
