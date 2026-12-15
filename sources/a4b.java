// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g4b b;

    public /* synthetic */ a4b(g4b g4bVar, byte b) {
        this.a = b;
        this.b = g4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g4b g4bVar = this.b;
        switch (b) {
            case 0:
                g4bVar.b();
                break;
            case 1:
                r4b r4bVar = g4bVar.a;
                if (!g4bVar.u) {
                    g4bVar.v = false;
                    if (g4bVar.o) {
                        g4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - g4bVar.m) / 1000.0f, 0.25f);
                        float f = g4bVar.n + min;
                        g4bVar.n = f;
                        float f2 = g4bVar.j.f(f > bm.U1(0.1f, 1.0f, g4bVar.t), min);
                        float f3 = g4bVar.k.f(g4bVar.n > bm.U1(0.1f, 1.0f, g4bVar.t), min);
                        float f4 = g4bVar.i.f(g4bVar.j.b(0.5f), min);
                        float f5 = g4bVar.h.f(g4bVar.j.b(0.5f) && g4bVar.i.b(0.5f), min);
                        g4bVar.m = currentTimeMillis;
                        if (g4bVar.j.c() && g4bVar.i.c() && g4bVar.h.c() && !g4bVar.p) {
                            g4bVar.p = true;
                            bm.f3(new a4b(g4bVar, (byte) 2));
                        }
                        if (g4bVar.j.c() && g4bVar.i.c() && g4bVar.h.b(0.25f) && !g4bVar.q) {
                            g4bVar.q = true;
                            bm.f3(new a4b(g4bVar, (byte) 3));
                        }
                        l4b l4bVar = g4bVar.b;
                        if (l4bVar != null) {
                            c4b c4bVar = g4bVar.h;
                            b4b b4bVar = c4bVar.b;
                            float f6 = c4bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            b4b b4bVar2 = c4bVar.i;
                            boolean z = b4bVar == b4bVar2;
                            b4b b4bVar3 = c4bVar.c;
                            boolean z2 = b4bVar3 == b4bVar2;
                            b4b b4bVar4 = c4bVar.d;
                            l4bVar.a(b4bVar, f7, z, b4bVar3, f6, z2, b4bVar4, f6 + 1.0f, b4bVar4 == b4bVar2);
                        }
                        l4b l4bVar2 = g4bVar.c;
                        if (l4bVar2 != null) {
                            c4b c4bVar2 = g4bVar.i;
                            b4b b4bVar5 = c4bVar2.b;
                            float f8 = c4bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            b4b b4bVar6 = c4bVar2.i;
                            boolean z3 = b4bVar5 == b4bVar6;
                            b4b b4bVar7 = c4bVar2.c;
                            boolean z4 = b4bVar7 == b4bVar6;
                            b4b b4bVar8 = c4bVar2.d;
                            l4bVar2.a(b4bVar5, f9, z3, b4bVar7, f8, z4, b4bVar8, f8 + 1.0f, b4bVar8 == b4bVar6);
                        }
                        l4b l4bVar3 = g4bVar.d;
                        if (l4bVar3 != null) {
                            c4b c4bVar3 = g4bVar.k;
                            b4b b4bVar9 = c4bVar3.b;
                            float f10 = c4bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            b4b b4bVar10 = c4bVar3.i;
                            boolean z5 = b4bVar9 == b4bVar10;
                            b4b b4bVar11 = c4bVar3.c;
                            boolean z6 = b4bVar11 == b4bVar10;
                            b4b b4bVar12 = c4bVar3.d;
                            l4bVar3.a(b4bVar9, f11, z5, b4bVar11, f10, z6, b4bVar12, f10 + 1.0f, b4bVar12 == b4bVar10);
                        }
                        r4bVar.g(0, ((f4b) g4bVar.i.c).c, true);
                        j4b j4bVar = r4bVar.c;
                        c4b c4bVar4 = g4bVar.h;
                        b4b b4bVar13 = c4bVar4.b;
                        e4b e4bVar = (e4b) b4bVar13;
                        float f12 = c4bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        b4b b4bVar14 = c4bVar4.i;
                        boolean z7 = b4bVar13 == b4bVar14;
                        b4b b4bVar15 = c4bVar4.c;
                        e4b e4bVar2 = (e4b) b4bVar15;
                        boolean z8 = b4bVar15 == b4bVar14;
                        b4b b4bVar16 = c4bVar4.d;
                        e4b e4bVar3 = (e4b) b4bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = b4bVar16 == b4bVar14;
                        c4b c4bVar5 = g4bVar.j;
                        d4b d4bVar = (d4b) c4bVar5.b;
                        float f15 = c4bVar5.e - f2;
                        d4b d4bVar2 = (d4b) c4bVar5.c;
                        d4b d4bVar3 = (d4b) c4bVar5.d;
                        j4bVar.a = e4bVar;
                        j4bVar.b = e4bVar2;
                        j4bVar.c = e4bVar3;
                        j4bVar.d = f13;
                        j4bVar.e = f12;
                        j4bVar.f = f14;
                        j4bVar.h = z7;
                        j4bVar.n = z8;
                        j4bVar.r = z9;
                        j4bVar.s = d4bVar;
                        j4bVar.w = d4bVar2;
                        j4bVar.x = d4bVar3;
                        j4bVar.y = f15 - 1.0f;
                        j4bVar.E = f15;
                        j4bVar.F = f15 + 1.0f;
                        j4bVar.invalidate();
                        g4bVar.u = false;
                        g4bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                g4bVar.o = false;
                g4bVar.a.c.c();
                d1b d1bVar = g4bVar.r;
                if (d1bVar != null) {
                    d1bVar.run();
                    break;
                }
                break;
            default:
                d1b d1bVar2 = g4bVar.s;
                if (d1bVar2 != null) {
                    d1bVar2.run();
                    break;
                }
                break;
        }
    }
}
