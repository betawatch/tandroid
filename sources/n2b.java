// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t2b b;

    public /* synthetic */ n2b(t2b t2bVar, byte b) {
        this.a = b;
        this.b = t2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t2b t2bVar = this.b;
        switch (b) {
            case 0:
                t2bVar.b();
                break;
            case 1:
                d3b d3bVar = t2bVar.a;
                if (!t2bVar.u) {
                    t2bVar.v = false;
                    if (t2bVar.o) {
                        t2bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - t2bVar.m) / 1000.0f, 0.25f);
                        float f = t2bVar.n + min;
                        t2bVar.n = f;
                        float f2 = t2bVar.j.f(f > bm.U1(0.1f, 1.0f, t2bVar.t), min);
                        float f3 = t2bVar.k.f(t2bVar.n > bm.U1(0.1f, 1.0f, t2bVar.t), min);
                        float f4 = t2bVar.i.f(t2bVar.j.b(0.5f), min);
                        float f5 = t2bVar.h.f(t2bVar.j.b(0.5f) && t2bVar.i.b(0.5f), min);
                        t2bVar.m = currentTimeMillis;
                        if (t2bVar.j.c() && t2bVar.i.c() && t2bVar.h.c() && !t2bVar.p) {
                            t2bVar.p = true;
                            bm.f3(new n2b(t2bVar, (byte) 2));
                        }
                        if (t2bVar.j.c() && t2bVar.i.c() && t2bVar.h.b(0.25f) && !t2bVar.q) {
                            t2bVar.q = true;
                            bm.f3(new n2b(t2bVar, (byte) 3));
                        }
                        y2b y2bVar = t2bVar.b;
                        if (y2bVar != null) {
                            p2b p2bVar = t2bVar.h;
                            o2b o2bVar = p2bVar.b;
                            float f6 = p2bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            o2b o2bVar2 = p2bVar.i;
                            boolean z = o2bVar == o2bVar2;
                            o2b o2bVar3 = p2bVar.c;
                            boolean z2 = o2bVar3 == o2bVar2;
                            o2b o2bVar4 = p2bVar.d;
                            y2bVar.a(o2bVar, f7, z, o2bVar3, f6, z2, o2bVar4, f6 + 1.0f, o2bVar4 == o2bVar2);
                        }
                        y2b y2bVar2 = t2bVar.c;
                        if (y2bVar2 != null) {
                            p2b p2bVar2 = t2bVar.i;
                            o2b o2bVar5 = p2bVar2.b;
                            float f8 = p2bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            o2b o2bVar6 = p2bVar2.i;
                            boolean z3 = o2bVar5 == o2bVar6;
                            o2b o2bVar7 = p2bVar2.c;
                            boolean z4 = o2bVar7 == o2bVar6;
                            o2b o2bVar8 = p2bVar2.d;
                            y2bVar2.a(o2bVar5, f9, z3, o2bVar7, f8, z4, o2bVar8, f8 + 1.0f, o2bVar8 == o2bVar6);
                        }
                        y2b y2bVar3 = t2bVar.d;
                        if (y2bVar3 != null) {
                            p2b p2bVar3 = t2bVar.k;
                            o2b o2bVar9 = p2bVar3.b;
                            float f10 = p2bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            o2b o2bVar10 = p2bVar3.i;
                            boolean z5 = o2bVar9 == o2bVar10;
                            o2b o2bVar11 = p2bVar3.c;
                            boolean z6 = o2bVar11 == o2bVar10;
                            o2b o2bVar12 = p2bVar3.d;
                            y2bVar3.a(o2bVar9, f11, z5, o2bVar11, f10, z6, o2bVar12, f10 + 1.0f, o2bVar12 == o2bVar10);
                        }
                        d3bVar.g(0, ((s2b) t2bVar.i.c).c, true);
                        w2b w2bVar = d3bVar.c;
                        p2b p2bVar4 = t2bVar.h;
                        o2b o2bVar13 = p2bVar4.b;
                        r2b r2bVar = (r2b) o2bVar13;
                        float f12 = p2bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        o2b o2bVar14 = p2bVar4.i;
                        boolean z7 = o2bVar13 == o2bVar14;
                        o2b o2bVar15 = p2bVar4.c;
                        r2b r2bVar2 = (r2b) o2bVar15;
                        boolean z8 = o2bVar15 == o2bVar14;
                        o2b o2bVar16 = p2bVar4.d;
                        r2b r2bVar3 = (r2b) o2bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = o2bVar16 == o2bVar14;
                        p2b p2bVar5 = t2bVar.j;
                        q2b q2bVar = (q2b) p2bVar5.b;
                        float f15 = p2bVar5.e - f2;
                        q2b q2bVar2 = (q2b) p2bVar5.c;
                        q2b q2bVar3 = (q2b) p2bVar5.d;
                        w2bVar.a = r2bVar;
                        w2bVar.b = r2bVar2;
                        w2bVar.c = r2bVar3;
                        w2bVar.d = f13;
                        w2bVar.e = f12;
                        w2bVar.f = f14;
                        w2bVar.h = z7;
                        w2bVar.n = z8;
                        w2bVar.r = z9;
                        w2bVar.s = q2bVar;
                        w2bVar.w = q2bVar2;
                        w2bVar.x = q2bVar3;
                        w2bVar.y = f15 - 1.0f;
                        w2bVar.E = f15;
                        w2bVar.F = f15 + 1.0f;
                        w2bVar.invalidate();
                        t2bVar.u = false;
                        t2bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                t2bVar.o = false;
                t2bVar.a.c.c();
                tza tzaVar = t2bVar.r;
                if (tzaVar != null) {
                    tzaVar.run();
                    break;
                }
                break;
            default:
                tza tzaVar2 = t2bVar.s;
                if (tzaVar2 != null) {
                    tzaVar2.run();
                    break;
                }
                break;
        }
    }
}
