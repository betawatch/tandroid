// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p1b b;

    public /* synthetic */ j1b(p1b p1bVar, byte b) {
        this.a = b;
        this.b = p1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p1b p1bVar = this.b;
        switch (b) {
            case 0:
                p1bVar.b();
                break;
            case 1:
                z1b z1bVar = p1bVar.a;
                if (!p1bVar.u) {
                    p1bVar.v = false;
                    if (p1bVar.o) {
                        p1bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - p1bVar.m) / 1000.0f, 0.25f);
                        float f = p1bVar.n + min;
                        p1bVar.n = f;
                        float f2 = p1bVar.j.f(f > pl.T1(0.1f, 1.0f, p1bVar.t), min);
                        float f3 = p1bVar.k.f(p1bVar.n > pl.T1(0.1f, 1.0f, p1bVar.t), min);
                        float f4 = p1bVar.i.f(p1bVar.j.b(0.5f), min);
                        float f5 = p1bVar.h.f(p1bVar.j.b(0.5f) && p1bVar.i.b(0.5f), min);
                        p1bVar.m = currentTimeMillis;
                        if (p1bVar.j.c() && p1bVar.i.c() && p1bVar.h.c() && !p1bVar.p) {
                            p1bVar.p = true;
                            pl.e3(new j1b(p1bVar, (byte) 2));
                        }
                        if (p1bVar.j.c() && p1bVar.i.c() && p1bVar.h.b(0.25f) && !p1bVar.q) {
                            p1bVar.q = true;
                            pl.e3(new j1b(p1bVar, (byte) 3));
                        }
                        u1b u1bVar = p1bVar.b;
                        if (u1bVar != null) {
                            l1b l1bVar = p1bVar.h;
                            k1b k1bVar = l1bVar.b;
                            float f6 = l1bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            k1b k1bVar2 = l1bVar.i;
                            boolean z = k1bVar == k1bVar2;
                            k1b k1bVar3 = l1bVar.c;
                            boolean z2 = k1bVar3 == k1bVar2;
                            k1b k1bVar4 = l1bVar.d;
                            u1bVar.a(k1bVar, f7, z, k1bVar3, f6, z2, k1bVar4, f6 + 1.0f, k1bVar4 == k1bVar2);
                        }
                        u1b u1bVar2 = p1bVar.c;
                        if (u1bVar2 != null) {
                            l1b l1bVar2 = p1bVar.i;
                            k1b k1bVar5 = l1bVar2.b;
                            float f8 = l1bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            k1b k1bVar6 = l1bVar2.i;
                            boolean z3 = k1bVar5 == k1bVar6;
                            k1b k1bVar7 = l1bVar2.c;
                            boolean z4 = k1bVar7 == k1bVar6;
                            k1b k1bVar8 = l1bVar2.d;
                            u1bVar2.a(k1bVar5, f9, z3, k1bVar7, f8, z4, k1bVar8, f8 + 1.0f, k1bVar8 == k1bVar6);
                        }
                        u1b u1bVar3 = p1bVar.d;
                        if (u1bVar3 != null) {
                            l1b l1bVar3 = p1bVar.k;
                            k1b k1bVar9 = l1bVar3.b;
                            float f10 = l1bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            k1b k1bVar10 = l1bVar3.i;
                            boolean z5 = k1bVar9 == k1bVar10;
                            k1b k1bVar11 = l1bVar3.c;
                            boolean z6 = k1bVar11 == k1bVar10;
                            k1b k1bVar12 = l1bVar3.d;
                            u1bVar3.a(k1bVar9, f11, z5, k1bVar11, f10, z6, k1bVar12, f10 + 1.0f, k1bVar12 == k1bVar10);
                        }
                        z1bVar.g(0, ((o1b) p1bVar.i.c).c, true);
                        s1b s1bVar = z1bVar.c;
                        l1b l1bVar4 = p1bVar.h;
                        k1b k1bVar13 = l1bVar4.b;
                        n1b n1bVar = (n1b) k1bVar13;
                        float f12 = l1bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        k1b k1bVar14 = l1bVar4.i;
                        boolean z7 = k1bVar13 == k1bVar14;
                        k1b k1bVar15 = l1bVar4.c;
                        n1b n1bVar2 = (n1b) k1bVar15;
                        boolean z8 = k1bVar15 == k1bVar14;
                        k1b k1bVar16 = l1bVar4.d;
                        n1b n1bVar3 = (n1b) k1bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = k1bVar16 == k1bVar14;
                        l1b l1bVar5 = p1bVar.j;
                        m1b m1bVar = (m1b) l1bVar5.b;
                        float f15 = l1bVar5.e - f2;
                        m1b m1bVar2 = (m1b) l1bVar5.c;
                        m1b m1bVar3 = (m1b) l1bVar5.d;
                        s1bVar.a = n1bVar;
                        s1bVar.b = n1bVar2;
                        s1bVar.c = n1bVar3;
                        s1bVar.d = f13;
                        s1bVar.e = f12;
                        s1bVar.f = f14;
                        s1bVar.h = z7;
                        s1bVar.n = z8;
                        s1bVar.r = z9;
                        s1bVar.s = m1bVar;
                        s1bVar.w = m1bVar2;
                        s1bVar.x = m1bVar3;
                        s1bVar.y = f15 - 1.0f;
                        s1bVar.E = f15;
                        s1bVar.F = f15 + 1.0f;
                        s1bVar.invalidate();
                        p1bVar.u = false;
                        p1bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                p1bVar.o = false;
                p1bVar.a.c.c();
                pya pyaVar = p1bVar.r;
                if (pyaVar != null) {
                    pyaVar.run();
                    break;
                }
                break;
            default:
                pya pyaVar2 = p1bVar.s;
                if (pyaVar2 != null) {
                    pyaVar2.run();
                    break;
                }
                break;
        }
    }
}
