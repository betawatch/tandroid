// default package

import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ria implements az4 {
    public static final ria a;
    private static final oha descriptor;

    static {
        ria riaVar = new ria();
        a = riaVar;
        op8 op8Var = new op8("com.google.firebase.sessions.SessionData", riaVar, 3);
        op8Var.j("sessionDetails", false);
        op8Var.j("backgroundTime", true);
        op8Var.j("processDataMap", true);
        descriptor = op8Var;
    }

    @Override // az4
    public final t36[] a() {
        return new t36[]{via.a, t5e.a(t1c.a), t5e.a((t36) tia.d[2].getValue())};
    }

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        tia tiaVar = (tia) obj;
        tiaVar.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        w86[] w86VarArr = tia.d;
        via viaVar = via.a;
        xia xiaVar = tiaVar.a;
        Map map = tiaVar.c;
        v1c v1cVar = tiaVar.b;
        a2.i(ohaVar, 0, viaVar, xiaVar);
        if (a2.p(ohaVar) || v1cVar != null) {
            a2.h(ohaVar, 1, t1c.a, v1cVar);
        }
        if (a2.p(ohaVar) || map != null) {
            a2.h(ohaVar, 2, (t36) w86VarArr[2].getValue(), map);
        }
        a2.l(ohaVar);
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        w86[] w86VarArr = tia.d;
        xia xiaVar = null;
        boolean z = true;
        int i = 0;
        v1c v1cVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(ohaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                xiaVar = (xia) a2.k(ohaVar, 0, via.a, xiaVar);
                i |= 1;
            } else if (b == 1) {
                v1cVar = (v1c) a2.j(ohaVar, 1, t1c.a, v1cVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new k36(b);
                }
                map = (Map) a2.j(ohaVar, 2, (t36) w86VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(ohaVar);
        return new tia(i, xiaVar, v1cVar, map);
    }

    @Override // t36
    public final oha d() {
        return descriptor;
    }
}
