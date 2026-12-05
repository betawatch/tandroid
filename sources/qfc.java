// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class qfc {
    public final int a;

    public qfc() {
        int i = rfc.K;
        rfc.K = i + 1;
        this.a = i;
    }

    public static void h(qfc qfcVar) {
        if (rfc.M == null) {
            rfc.M = new HashMap();
        }
        if (rfc.L == null) {
            rfc.L = new LongSparseArray();
        }
        Class<?> cls = qfcVar.getClass();
        if (rfc.M.containsKey(cls)) {
            return;
        }
        rfc.M.put(cls, qfcVar);
        rfc.L.put(qfcVar.a, qfcVar);
    }

    public boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.J(rfcVar2);
    }

    public View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        o5 o5Var = new o5(i, hvbVar, context);
        o5Var.setLayoutParams(j0f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.K(rfcVar2);
    }

    public boolean f() {
        return !(this instanceof mq9);
    }

    public boolean g() {
        return this instanceof e32;
    }

    public void a(td9 td9Var, View view, rfc rfcVar) {
    }

    public void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
    }
}
