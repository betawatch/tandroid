// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sia implements bz4 {
    public static final sia a;
    private static final pha descriptor;

    static {
        sia siaVar = new sia();
        a = siaVar;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.SessionData", siaVar, 3);
        pp8Var.j("sessionDetails", false);
        pp8Var.j("backgroundTime", true);
        pp8Var.j("processDataMap", true);
        descriptor = pp8Var;
    }

    @Override // bz4
    public final u36[] a() {
        return new u36[]{wia.a, v5e.a(v1c.a), v5e.a((u36) uia.d[2].getValue())};
    }

    @Override // u36
    public final void b(k40 k40Var, Object obj) {
        uia uiaVar = (uia) obj;
        uiaVar.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        x86[] x86VarArr = uia.d;
        wia wiaVar = wia.a;
        yia yiaVar = uiaVar.a;
        Map map = uiaVar.c;
        x1c x1cVar = uiaVar.b;
        a2.i(phaVar, 0, wiaVar, yiaVar);
        if (a2.p(phaVar) || x1cVar != null) {
            a2.h(phaVar, 1, v1c.a, x1cVar);
        }
        if (a2.p(phaVar) || map != null) {
            a2.h(phaVar, 2, (u36) x86VarArr[2].getValue(), map);
        }
        a2.l(phaVar);
    }

    @Override // u36
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        x86[] x86VarArr = uia.d;
        yia yiaVar = null;
        boolean z = true;
        int i = 0;
        x1c x1cVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(phaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                yiaVar = (yia) a2.k(phaVar, 0, wia.a, yiaVar);
                i |= 1;
            } else if (b == 1) {
                x1cVar = (x1c) a2.j(phaVar, 1, v1c.a, x1cVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new l36(b);
                }
                map = (Map) a2.j(phaVar, 2, (u36) x86VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(phaVar);
        return new uia(i, yiaVar, x1cVar, map);
    }

    @Override // u36
    public final pha d() {
        return descriptor;
    }
}
