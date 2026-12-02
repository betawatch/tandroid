// default package

import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class kea implements yw4 {
    public static final kea a;
    private static final mda descriptor;

    static {
        kea keaVar = new kea();
        a = keaVar;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.SessionData", keaVar, 3);
        kl8Var.j("sessionDetails", false);
        kl8Var.j("backgroundTime", true);
        kl8Var.j("processDataMap", true);
        descriptor = kl8Var;
    }

    @Override // yw4
    public final i06[] a() {
        return new i06[]{oea.a, l0e.a(qwb.a), l0e.a((i06) mea.d[2].getValue())};
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        mea meaVar = (mea) obj;
        meaVar.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        j56[] j56VarArr = mea.d;
        oea oeaVar = oea.a;
        qea qeaVar = meaVar.a;
        Map map = meaVar.c;
        swb swbVar = meaVar.b;
        a2.i(mdaVar, 0, oeaVar, qeaVar);
        if (a2.p(mdaVar) || swbVar != null) {
            a2.h(mdaVar, 1, qwb.a, swbVar);
        }
        if (a2.p(mdaVar) || map != null) {
            a2.h(mdaVar, 2, (i06) j56VarArr[2].getValue(), map);
        }
        a2.l(mdaVar);
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        j56[] j56VarArr = mea.d;
        qea qeaVar = null;
        boolean z = true;
        int i = 0;
        swb swbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(mdaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                qeaVar = (qea) a2.k(mdaVar, 0, oea.a, qeaVar);
                i |= 1;
            } else if (b == 1) {
                swbVar = (swb) a2.j(mdaVar, 1, qwb.a, swbVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new zz5(b);
                }
                map = (Map) a2.j(mdaVar, 2, (i06) j56VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(mdaVar);
        return new mea(i, qeaVar, swbVar, map);
    }

    @Override // i06
    public final mda d() {
        return descriptor;
    }
}
