// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rga implements iy4 {
    public static final rga a;
    private static final tfa descriptor;

    static {
        rga rgaVar = new rga();
        a = rgaVar;
        on8 on8Var = new on8("com.google.firebase.sessions.SessionData", rgaVar, 3);
        on8Var.j("sessionDetails", false);
        on8Var.j("backgroundTime", true);
        on8Var.j("processDataMap", true);
        descriptor = on8Var;
    }

    @Override // iy4
    public final s16[] a() {
        return new s16[]{vga.a, f3e.a(gzb.a), f3e.a((s16) tga.d[2].getValue())};
    }

    @Override // s16
    public final void b(f40 f40Var, Object obj) {
        tga tgaVar = (tga) obj;
        tgaVar.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        t66[] t66VarArr = tga.d;
        vga vgaVar = vga.a;
        xga xgaVar = tgaVar.a;
        Map map = tgaVar.c;
        izb izbVar = tgaVar.b;
        a2.i(tfaVar, 0, vgaVar, xgaVar);
        if (a2.p(tfaVar) || izbVar != null) {
            a2.h(tfaVar, 1, gzb.a, izbVar);
        }
        if (a2.p(tfaVar) || map != null) {
            a2.h(tfaVar, 2, (s16) t66VarArr[2].getValue(), map);
        }
        a2.l(tfaVar);
    }

    @Override // s16
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        t66[] t66VarArr = tga.d;
        xga xgaVar = null;
        boolean z = true;
        int i = 0;
        izb izbVar = null;
        Map map = null;
        while (z) {
            int c = b.c(tfaVar);
            if (c == -1) {
                z = false;
            } else if (c == 0) {
                xgaVar = (xga) b.k(tfaVar, 0, vga.a, xgaVar);
                i |= 1;
            } else if (c == 1) {
                izbVar = (izb) b.j(tfaVar, 1, gzb.a, izbVar);
                i |= 2;
            } else {
                if (c != 2) {
                    throw new j16(c);
                }
                map = (Map) b.j(tfaVar, 2, (s16) t66VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        b.o(tfaVar);
        return new tga(i, xgaVar, izbVar, map);
    }

    @Override // s16
    public final tfa d() {
        return descriptor;
    }
}
