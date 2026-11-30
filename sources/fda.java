// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fda implements cw4 {
    public static final fda a;
    private static final hca descriptor;

    static {
        fda fdaVar = new fda();
        a = fdaVar;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.SessionData", fdaVar, 3);
        ek8Var.j("sessionDetails", false);
        ek8Var.j("backgroundTime", true);
        ek8Var.j("processDataMap", true);
        descriptor = ek8Var;
    }

    @Override // cw4
    public final lz5[] a() {
        return new lz5[]{jda.a, hzd.a(jvb.a), hzd.a((lz5) hda.d[2].getValue())};
    }

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        hda hdaVar = (hda) obj;
        hdaVar.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        m46[] m46VarArr = hda.d;
        jda jdaVar = jda.a;
        lda ldaVar = hdaVar.a;
        Map map = hdaVar.c;
        lvb lvbVar = hdaVar.b;
        a2.i(hcaVar, 0, jdaVar, ldaVar);
        if (a2.p(hcaVar) || lvbVar != null) {
            a2.h(hcaVar, 1, jvb.a, lvbVar);
        }
        if (a2.p(hcaVar) || map != null) {
            a2.h(hcaVar, 2, (lz5) m46VarArr[2].getValue(), map);
        }
        a2.l(hcaVar);
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        m46[] m46VarArr = hda.d;
        lda ldaVar = null;
        boolean z = true;
        int i = 0;
        lvb lvbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(hcaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                ldaVar = (lda) a2.k(hcaVar, 0, jda.a, ldaVar);
                i |= 1;
            } else if (b == 1) {
                lvbVar = (lvb) a2.j(hcaVar, 1, jvb.a, lvbVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new cz5(b);
                }
                map = (Map) a2.j(hcaVar, 2, (lz5) m46VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(hcaVar);
        return new hda(i, ldaVar, lvbVar, map);
    }

    @Override // lz5
    public final hca d() {
        return descriptor;
    }
}
