// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class s1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1b b;

    public /* synthetic */ s1b(y1b y1bVar, byte b) {
        this.a = b;
        this.b = y1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y1b y1bVar = this.b;
        switch (b) {
            case 0:
                y1bVar.b();
                break;
            case 1:
                i2b i2bVar = y1bVar.a;
                if (!y1bVar.u) {
                    y1bVar.v = false;
                    if (y1bVar.o) {
                        y1bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - y1bVar.m) / 1000.0f, 0.25f);
                        float f = y1bVar.n + min;
                        y1bVar.n = f;
                        float f2 = y1bVar.j.f(f > ul.T1(0.1f, 1.0f, y1bVar.t), min);
                        float f3 = y1bVar.k.f(y1bVar.n > ul.T1(0.1f, 1.0f, y1bVar.t), min);
                        float f4 = y1bVar.i.f(y1bVar.j.b(0.5f), min);
                        float f5 = y1bVar.h.f(y1bVar.j.b(0.5f) && y1bVar.i.b(0.5f), min);
                        y1bVar.m = currentTimeMillis;
                        if (y1bVar.j.c() && y1bVar.i.c() && y1bVar.h.c() && !y1bVar.p) {
                            y1bVar.p = true;
                            ul.e3(new s1b(y1bVar, (byte) 2));
                        }
                        if (y1bVar.j.c() && y1bVar.i.c() && y1bVar.h.b(0.25f) && !y1bVar.q) {
                            y1bVar.q = true;
                            ul.e3(new s1b(y1bVar, (byte) 3));
                        }
                        d2b d2bVar = y1bVar.b;
                        if (d2bVar != null) {
                            u1b u1bVar = y1bVar.h;
                            t1b t1bVar = u1bVar.b;
                            float f6 = u1bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            t1b t1bVar2 = u1bVar.i;
                            boolean z = t1bVar == t1bVar2;
                            t1b t1bVar3 = u1bVar.c;
                            boolean z2 = t1bVar3 == t1bVar2;
                            t1b t1bVar4 = u1bVar.d;
                            d2bVar.a(t1bVar, f7, z, t1bVar3, f6, z2, t1bVar4, f6 + 1.0f, t1bVar4 == t1bVar2);
                        }
                        d2b d2bVar2 = y1bVar.c;
                        if (d2bVar2 != null) {
                            u1b u1bVar2 = y1bVar.i;
                            t1b t1bVar5 = u1bVar2.b;
                            float f8 = u1bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            t1b t1bVar6 = u1bVar2.i;
                            boolean z3 = t1bVar5 == t1bVar6;
                            t1b t1bVar7 = u1bVar2.c;
                            boolean z4 = t1bVar7 == t1bVar6;
                            t1b t1bVar8 = u1bVar2.d;
                            d2bVar2.a(t1bVar5, f9, z3, t1bVar7, f8, z4, t1bVar8, f8 + 1.0f, t1bVar8 == t1bVar6);
                        }
                        d2b d2bVar3 = y1bVar.d;
                        if (d2bVar3 != null) {
                            u1b u1bVar3 = y1bVar.k;
                            t1b t1bVar9 = u1bVar3.b;
                            float f10 = u1bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            t1b t1bVar10 = u1bVar3.i;
                            boolean z5 = t1bVar9 == t1bVar10;
                            t1b t1bVar11 = u1bVar3.c;
                            boolean z6 = t1bVar11 == t1bVar10;
                            t1b t1bVar12 = u1bVar3.d;
                            d2bVar3.a(t1bVar9, f11, z5, t1bVar11, f10, z6, t1bVar12, f10 + 1.0f, t1bVar12 == t1bVar10);
                        }
                        i2bVar.g(0, ((x1b) y1bVar.i.c).c, true);
                        b2b b2bVar = i2bVar.c;
                        u1b u1bVar4 = y1bVar.h;
                        t1b t1bVar13 = u1bVar4.b;
                        w1b w1bVar = (w1b) t1bVar13;
                        float f12 = u1bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        t1b t1bVar14 = u1bVar4.i;
                        boolean z7 = t1bVar13 == t1bVar14;
                        t1b t1bVar15 = u1bVar4.c;
                        w1b w1bVar2 = (w1b) t1bVar15;
                        boolean z8 = t1bVar15 == t1bVar14;
                        t1b t1bVar16 = u1bVar4.d;
                        w1b w1bVar3 = (w1b) t1bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = t1bVar16 == t1bVar14;
                        u1b u1bVar5 = y1bVar.j;
                        v1b v1bVar = (v1b) u1bVar5.b;
                        float f15 = u1bVar5.e - f2;
                        v1b v1bVar2 = (v1b) u1bVar5.c;
                        v1b v1bVar3 = (v1b) u1bVar5.d;
                        b2bVar.a = w1bVar;
                        b2bVar.b = w1bVar2;
                        b2bVar.c = w1bVar3;
                        b2bVar.d = f13;
                        b2bVar.e = f12;
                        b2bVar.f = f14;
                        b2bVar.h = z7;
                        b2bVar.n = z8;
                        b2bVar.r = z9;
                        b2bVar.s = v1bVar;
                        b2bVar.w = v1bVar2;
                        b2bVar.x = v1bVar3;
                        b2bVar.y = f15 - 1.0f;
                        b2bVar.E = f15;
                        b2bVar.F = f15 + 1.0f;
                        b2bVar.invalidate();
                        y1bVar.u = false;
                        y1bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                y1bVar.o = false;
                y1bVar.a.c.c();
                yya yyaVar = y1bVar.r;
                if (yyaVar != null) {
                    yyaVar.run();
                    break;
                }
                break;
            default:
                yya yyaVar2 = y1bVar.s;
                if (yyaVar2 != null) {
                    yyaVar2.run();
                    break;
                }
                break;
        }
    }
}
