// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class r8a implements tv4 {
    public static final r8a a;
    private static final u7a descriptor;

    static {
        r8a r8aVar = new r8a();
        a = r8aVar;
        kj8 kj8Var = new kj8("com.google.firebase.sessions.SessionData", r8aVar, 3);
        kj8Var.j("sessionDetails", false);
        kj8Var.j("backgroundTime", true);
        kj8Var.j("processDataMap", true);
        descriptor = kj8Var;
    }

    @Override // tv4
    public final ry5[] a() {
        return new ry5[]{v8a.a, w4h.a(oye.a), w4h.a((ry5) t8a.d[2].getValue())};
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        t8a t8aVar = (t8a) obj;
        t8aVar.getClass();
        u7a u7aVar = descriptor;
        x40 a2 = x40Var.a(u7aVar);
        q36[] q36VarArr = t8a.d;
        v8a v8aVar = v8a.a;
        x8a x8aVar = t8aVar.a;
        Map map = t8aVar.c;
        qye qyeVar = t8aVar.b;
        a2.i(u7aVar, 0, v8aVar, x8aVar);
        if (a2.p(u7aVar) || qyeVar != null) {
            a2.h(u7aVar, 1, oye.a, qyeVar);
        }
        if (a2.p(u7aVar) || map != null) {
            a2.h(u7aVar, 2, (ry5) q36VarArr[2].getValue(), map);
        }
        a2.l(u7aVar);
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        u7a u7aVar = descriptor;
        gti a2 = gtiVar.a(u7aVar);
        q36[] q36VarArr = t8a.d;
        x8a x8aVar = null;
        boolean z = true;
        int i = 0;
        qye qyeVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(u7aVar);
            if (b == -1) {
                z = false;
            } else if (b == 0) {
                x8aVar = (x8a) a2.k(u7aVar, 0, v8a.a, x8aVar);
                i |= 1;
            } else if (b == 1) {
                qyeVar = (qye) a2.j(u7aVar, 1, oye.a, qyeVar);
                i |= 2;
            } else {
                if (b != 2) {
                    throw new iy5(b);
                }
                map = (Map) a2.j(u7aVar, 2, (ry5) q36VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        a2.o(u7aVar);
        return new t8a(i, x8aVar, qyeVar, map);
    }

    @Override // ry5
    public final u7a d() {
        return descriptor;
    }
}
