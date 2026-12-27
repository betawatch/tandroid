// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bra implements c45 {
    public static final bra a;
    private static final ypa descriptor;

    static {
        bra braVar = new bra();
        a = braVar;
        qw8 qw8Var = new qw8("com.google.firebase.sessions.SessionData", braVar, 3);
        qw8Var.j("sessionDetails", false);
        qw8Var.j("backgroundTime", true);
        qw8Var.j("processDataMap", true);
        descriptor = qw8Var;
    }

    @Override // c45
    public final y96[] a() {
        return new y96[]{fra.a, a1g.a(ytd.a), a1g.a((y96) dra.d[2].getValue())};
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        dra draVar = (dra) obj;
        draVar.getClass();
        ypa ypaVar = descriptor;
        s50 a2 = s50Var.a(ypaVar);
        cf6[] cf6VarArr = dra.d;
        fra fraVar = fra.a;
        hra hraVar = draVar.a;
        Map map = draVar.c;
        aud audVar = draVar.b;
        a2.i(ypaVar, 0, fraVar, hraVar);
        if (a2.p(ypaVar) || audVar != null) {
            a2.h(ypaVar, 1, ytd.a, audVar);
        }
        if (a2.p(ypaVar) || map != null) {
            a2.h(ypaVar, 2, (y96) cf6VarArr[2].getValue(), map);
        }
        a2.l(ypaVar);
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        ypa ypaVar = descriptor;
        mqh b = mqhVar.b(ypaVar);
        cf6[] cf6VarArr = dra.d;
        hra hraVar = null;
        boolean z = true;
        int i = 0;
        aud audVar = null;
        Map map = null;
        while (z) {
            int c = b.c(ypaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                hraVar = (hra) b.k(ypaVar, 0, fra.a, hraVar);
                i |= 1;
            } else if (c == 1) {
                audVar = (aud) b.j(ypaVar, 1, ytd.a, audVar);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new p96(c);
                }
                map = (Map) b.j(ypaVar, 2, (y96) cf6VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        b.o(ypaVar);
        return new dra(i, hraVar, audVar, map);
    }

    @Override // y96
    public final ypa d() {
        return descriptor;
    }
}
