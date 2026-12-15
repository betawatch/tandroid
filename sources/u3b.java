// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4b b;

    public /* synthetic */ u3b(a4b a4bVar, byte b) {
        this.a = b;
        this.b = a4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a4b a4bVar = this.b;
        switch (b) {
            case 0:
                a4bVar.b();
                break;
            case 1:
                l4b l4bVar = a4bVar.a;
                if (!a4bVar.u) {
                    a4bVar.v = false;
                    if (a4bVar.o) {
                        a4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - a4bVar.m) / 1000.0f, 0.25f);
                        float f = a4bVar.n + min;
                        a4bVar.n = f;
                        float f2 = a4bVar.j.f(f > bm.U1(0.1f, 1.0f, a4bVar.t), min);
                        float f3 = a4bVar.k.f(a4bVar.n > bm.U1(0.1f, 1.0f, a4bVar.t), min);
                        float f4 = a4bVar.i.f(a4bVar.j.b(0.5f), min);
                        float f5 = a4bVar.h.f(a4bVar.j.b(0.5f) && a4bVar.i.b(0.5f), min);
                        a4bVar.m = currentTimeMillis;
                        if (a4bVar.j.c() && a4bVar.i.c() && a4bVar.h.c() && !a4bVar.p) {
                            a4bVar.p = true;
                            bm.f3(new u3b(a4bVar, (byte) 2));
                        }
                        if (a4bVar.j.c() && a4bVar.i.c() && a4bVar.h.b(0.25f) && !a4bVar.q) {
                            a4bVar.q = true;
                            bm.f3(new u3b(a4bVar, (byte) 3));
                        }
                        f4b f4bVar = a4bVar.b;
                        if (f4bVar != null) {
                            w3b w3bVar = a4bVar.h;
                            v3b v3bVar = w3bVar.b;
                            float f6 = w3bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            v3b v3bVar2 = w3bVar.i;
                            boolean z = v3bVar == v3bVar2;
                            v3b v3bVar3 = w3bVar.c;
                            boolean z2 = v3bVar3 == v3bVar2;
                            v3b v3bVar4 = w3bVar.d;
                            f4bVar.a(v3bVar, f7, z, v3bVar3, f6, z2, v3bVar4, f6 + 1.0f, v3bVar4 == v3bVar2);
                        }
                        f4b f4bVar2 = a4bVar.c;
                        if (f4bVar2 != null) {
                            w3b w3bVar2 = a4bVar.i;
                            v3b v3bVar5 = w3bVar2.b;
                            float f8 = w3bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            v3b v3bVar6 = w3bVar2.i;
                            boolean z3 = v3bVar5 == v3bVar6;
                            v3b v3bVar7 = w3bVar2.c;
                            boolean z4 = v3bVar7 == v3bVar6;
                            v3b v3bVar8 = w3bVar2.d;
                            f4bVar2.a(v3bVar5, f9, z3, v3bVar7, f8, z4, v3bVar8, f8 + 1.0f, v3bVar8 == v3bVar6);
                        }
                        f4b f4bVar3 = a4bVar.d;
                        if (f4bVar3 != null) {
                            w3b w3bVar3 = a4bVar.k;
                            v3b v3bVar9 = w3bVar3.b;
                            float f10 = w3bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            v3b v3bVar10 = w3bVar3.i;
                            boolean z5 = v3bVar9 == v3bVar10;
                            v3b v3bVar11 = w3bVar3.c;
                            boolean z6 = v3bVar11 == v3bVar10;
                            v3b v3bVar12 = w3bVar3.d;
                            f4bVar3.a(v3bVar9, f11, z5, v3bVar11, f10, z6, v3bVar12, f10 + 1.0f, v3bVar12 == v3bVar10);
                        }
                        l4bVar.g(0, ((z3b) a4bVar.i.c).c, true);
                        d4b d4bVar = l4bVar.c;
                        w3b w3bVar4 = a4bVar.h;
                        v3b v3bVar13 = w3bVar4.b;
                        y3b y3bVar = (y3b) v3bVar13;
                        float f12 = w3bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        v3b v3bVar14 = w3bVar4.i;
                        boolean z7 = v3bVar13 == v3bVar14;
                        v3b v3bVar15 = w3bVar4.c;
                        y3b y3bVar2 = (y3b) v3bVar15;
                        boolean z8 = v3bVar15 == v3bVar14;
                        v3b v3bVar16 = w3bVar4.d;
                        y3b y3bVar3 = (y3b) v3bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = v3bVar16 == v3bVar14;
                        w3b w3bVar5 = a4bVar.j;
                        x3b x3bVar = (x3b) w3bVar5.b;
                        float f15 = w3bVar5.e - f2;
                        x3b x3bVar2 = (x3b) w3bVar5.c;
                        x3b x3bVar3 = (x3b) w3bVar5.d;
                        d4bVar.a = y3bVar;
                        d4bVar.b = y3bVar2;
                        d4bVar.c = y3bVar3;
                        d4bVar.d = f13;
                        d4bVar.e = f12;
                        d4bVar.f = f14;
                        d4bVar.h = z7;
                        d4bVar.n = z8;
                        d4bVar.r = z9;
                        d4bVar.s = x3bVar;
                        d4bVar.w = x3bVar2;
                        d4bVar.x = x3bVar3;
                        d4bVar.y = f15 - 1.0f;
                        d4bVar.E = f15;
                        d4bVar.F = f15 + 1.0f;
                        d4bVar.invalidate();
                        a4bVar.u = false;
                        a4bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                a4bVar.o = false;
                a4bVar.a.c.c();
                x0b x0bVar = a4bVar.r;
                if (x0bVar != null) {
                    x0bVar.run();
                    break;
                }
                break;
            default:
                x0b x0bVar2 = a4bVar.s;
                if (x0bVar2 != null) {
                    x0bVar2.run();
                    break;
                }
                break;
        }
    }
}
