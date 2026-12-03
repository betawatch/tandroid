// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class bec {
    public final int a;

    public bec() {
        int i = cec.K;
        cec.K = i + 1;
        this.a = i;
    }

    public static void h(bec becVar) {
        if (cec.M == null) {
            cec.M = new HashMap();
        }
        if (cec.L == null) {
            cec.L = new LongSparseArray();
        }
        Class<?> cls = becVar.getClass();
        if (cec.M.containsKey(cls)) {
            return;
        }
        cec.M.put(cls, becVar);
        cec.L.put(becVar.a, becVar);
    }

    public boolean c(cec cecVar, cec cecVar2) {
        return cecVar.J(cecVar2);
    }

    public View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        o5 o5Var = new o5(i, stbVar, context);
        o5Var.setLayoutParams(sye.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(cec cecVar, cec cecVar2) {
        return cecVar.K(cecVar2);
    }

    public boolean f() {
        return !(this instanceof ip9);
    }

    public boolean g() {
        return this instanceof f32;
    }

    public void a(mc9 mc9Var, View view, cec cecVar) {
    }

    public void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
    }
}
