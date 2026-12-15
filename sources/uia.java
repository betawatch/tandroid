// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class uia implements dz4 {
    public static final uia a;
    private static final rha descriptor;

    static {
        uia uiaVar = new uia();
        a = uiaVar;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.SessionData", uiaVar, 3);
        rp8Var.j("sessionDetails", false);
        rp8Var.j("backgroundTime", true);
        rp8Var.j("processDataMap", true);
        descriptor = rp8Var;
    }

    @Override // dz4
    public final w36[] a() {
        return new w36[]{yia.a, x5e.a(x1c.a), x5e.a((w36) wia.d[2].getValue())};
    }

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        wia wiaVar = (wia) obj;
        wiaVar.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        z86[] z86VarArr = wia.d;
        yia yiaVar = yia.a;
        aja ajaVar = wiaVar.a;
        Map map = wiaVar.c;
        z1c z1cVar = wiaVar.b;
        a2.i(rhaVar, 0, yiaVar, ajaVar);
        if (a2.p(rhaVar) || z1cVar != null) {
            a2.h(rhaVar, 1, x1c.a, z1cVar);
        }
        if (a2.p(rhaVar) || map != null) {
            a2.h(rhaVar, 2, (w36) z86VarArr[2].getValue(), map);
        }
        a2.l(rhaVar);
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        z86[] z86VarArr = wia.d;
        aja ajaVar = null;
        boolean z = true;
        int i = 0;
        z1c z1cVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(rhaVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                ajaVar = (aja) a2.k(rhaVar, 0, yia.a, ajaVar);
                i |= 1;
            } else if (b == 1) {
                z1cVar = (z1c) a2.j(rhaVar, 1, x1c.a, z1cVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new n36(b);
                }
                map = (Map) a2.j(rhaVar, 2, (w36) z86VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(rhaVar);
        return new wia(i, ajaVar, z1cVar, map);
    }

    @Override // w36
    public final rha d() {
        return descriptor;
    }
}
