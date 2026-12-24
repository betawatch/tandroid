// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a6b b;

    public /* synthetic */ u5b(a6b a6bVar, byte b) {
        this.a = b;
        this.b = a6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a6b a6bVar = this.b;
        switch (b) {
            case 0:
                a6bVar.b();
                break;
            case 1:
                k6b k6bVar = a6bVar.a;
                if (!a6bVar.u) {
                    a6bVar.v = false;
                    if (a6bVar.o) {
                        a6bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - a6bVar.m) / 1000.0f, 0.25f);
                        float f = a6bVar.n + min;
                        a6bVar.n = f;
                        float f2 = a6bVar.j.f(f > bm.V1(0.1f, 1.0f, a6bVar.t), min);
                        float f3 = a6bVar.k.f(a6bVar.n > bm.V1(0.1f, 1.0f, a6bVar.t), min);
                        float f4 = a6bVar.i.f(a6bVar.j.b(0.5f), min);
                        float f5 = a6bVar.h.f(a6bVar.j.b(0.5f) && a6bVar.i.b(0.5f), min);
                        a6bVar.m = currentTimeMillis;
                        if (a6bVar.j.c() && a6bVar.i.c() && a6bVar.h.c() && !a6bVar.p) {
                            a6bVar.p = true;
                            bm.g3(new u5b(a6bVar, (byte) 2));
                        }
                        if (a6bVar.j.c() && a6bVar.i.c() && a6bVar.h.b(0.25f) && !a6bVar.q) {
                            a6bVar.q = true;
                            bm.g3(new u5b(a6bVar, (byte) 3));
                        }
                        f6b f6bVar = a6bVar.b;
                        if (f6bVar != null) {
                            w5b w5bVar = a6bVar.h;
                            v5b v5bVar = w5bVar.b;
                            float f6 = w5bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            v5b v5bVar2 = w5bVar.i;
                            boolean z = v5bVar == v5bVar2;
                            v5b v5bVar3 = w5bVar.c;
                            boolean z2 = v5bVar3 == v5bVar2;
                            v5b v5bVar4 = w5bVar.d;
                            f6bVar.a(v5bVar, f7, z, v5bVar3, f6, z2, v5bVar4, f6 + 1.0f, v5bVar4 == v5bVar2);
                        }
                        f6b f6bVar2 = a6bVar.c;
                        if (f6bVar2 != null) {
                            w5b w5bVar2 = a6bVar.i;
                            v5b v5bVar5 = w5bVar2.b;
                            float f8 = w5bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            v5b v5bVar6 = w5bVar2.i;
                            boolean z3 = v5bVar5 == v5bVar6;
                            v5b v5bVar7 = w5bVar2.c;
                            boolean z4 = v5bVar7 == v5bVar6;
                            v5b v5bVar8 = w5bVar2.d;
                            f6bVar2.a(v5bVar5, f9, z3, v5bVar7, f8, z4, v5bVar8, f8 + 1.0f, v5bVar8 == v5bVar6);
                        }
                        f6b f6bVar3 = a6bVar.d;
                        if (f6bVar3 != null) {
                            w5b w5bVar3 = a6bVar.k;
                            v5b v5bVar9 = w5bVar3.b;
                            float f10 = w5bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            v5b v5bVar10 = w5bVar3.i;
                            boolean z5 = v5bVar9 == v5bVar10;
                            v5b v5bVar11 = w5bVar3.c;
                            boolean z6 = v5bVar11 == v5bVar10;
                            v5b v5bVar12 = w5bVar3.d;
                            f6bVar3.a(v5bVar9, f11, z5, v5bVar11, f10, z6, v5bVar12, f10 + 1.0f, v5bVar12 == v5bVar10);
                        }
                        k6bVar.g(0, ((z5b) a6bVar.i.c).c, true);
                        d6b d6bVar = k6bVar.c;
                        w5b w5bVar4 = a6bVar.h;
                        v5b v5bVar13 = w5bVar4.b;
                        y5b y5bVar = (y5b) v5bVar13;
                        float f12 = w5bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        v5b v5bVar14 = w5bVar4.i;
                        boolean z7 = v5bVar13 == v5bVar14;
                        v5b v5bVar15 = w5bVar4.c;
                        y5b y5bVar2 = (y5b) v5bVar15;
                        boolean z8 = v5bVar15 == v5bVar14;
                        v5b v5bVar16 = w5bVar4.d;
                        y5b y5bVar3 = (y5b) v5bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = v5bVar16 == v5bVar14;
                        w5b w5bVar5 = a6bVar.j;
                        x5b x5bVar = (x5b) w5bVar5.b;
                        float f15 = w5bVar5.e - f2;
                        x5b x5bVar2 = (x5b) w5bVar5.c;
                        x5b x5bVar3 = (x5b) w5bVar5.d;
                        d6bVar.a = y5bVar;
                        d6bVar.b = y5bVar2;
                        d6bVar.c = y5bVar3;
                        d6bVar.d = f13;
                        d6bVar.e = f12;
                        d6bVar.f = f14;
                        d6bVar.h = z7;
                        d6bVar.n = z8;
                        d6bVar.r = z9;
                        d6bVar.s = x5bVar;
                        d6bVar.w = x5bVar2;
                        d6bVar.x = x5bVar3;
                        d6bVar.y = f15 - 1.0f;
                        d6bVar.E = f15;
                        d6bVar.F = f15 + 1.0f;
                        d6bVar.invalidate();
                        a6bVar.u = false;
                        a6bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                a6bVar.o = false;
                a6bVar.a.c.c();
                y2b y2bVar = a6bVar.r;
                if (y2bVar != null) {
                    y2bVar.run();
                    break;
                }
                break;
            default:
                y2b y2bVar2 = a6bVar.s;
                if (y2bVar2 != null) {
                    y2bVar2.run();
                    break;
                }
                break;
        }
    }
}
