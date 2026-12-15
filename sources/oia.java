// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class oia implements yy4 {
    public static final oia a;
    private static final lha descriptor;

    static {
        oia oiaVar = new oia();
        a = oiaVar;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.SessionData", oiaVar, 3);
        lp8Var.j("sessionDetails", false);
        lp8Var.j("backgroundTime", true);
        lp8Var.j("processDataMap", true);
        descriptor = lp8Var;
    }

    @Override // yy4
    public final r36[] a() {
        return new r36[]{sia.a, j5e.a(m1c.a), j5e.a((r36) qia.d[2].getValue())};
    }

    @Override // r36
    public final void b(k40 k40Var, Object obj) {
        qia qiaVar = (qia) obj;
        qiaVar.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        u86[] u86VarArr = qia.d;
        sia siaVar = sia.a;
        uia uiaVar = qiaVar.a;
        Map map = qiaVar.c;
        o1c o1cVar = qiaVar.b;
        a2.i(lhaVar, 0, siaVar, uiaVar);
        if (a2.p(lhaVar) || o1cVar != null) {
            a2.h(lhaVar, 1, m1c.a, o1cVar);
        }
        if (a2.p(lhaVar) || map != null) {
            a2.h(lhaVar, 2, (r36) u86VarArr[2].getValue(), map);
        }
        a2.l(lhaVar);
    }

    @Override // r36
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        u86[] u86VarArr = qia.d;
        uia uiaVar = null;
        boolean z = true;
        int i = 0;
        o1c o1cVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(lhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                uiaVar = (uia) a2.k(lhaVar, 0, sia.a, uiaVar);
                i |= 1;
            } else if (b == 1) {
                o1cVar = (o1c) a2.j(lhaVar, 1, m1c.a, o1cVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new i36(b);
                }
                map = (Map) a2.j(lhaVar, 2, (r36) u86VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(lhaVar);
        return new qia(i, uiaVar, o1cVar, map);
    }

    @Override // r36
    public final lha d() {
        return descriptor;
    }
}
