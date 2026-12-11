// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o2b b;

    public /* synthetic */ i2b(o2b o2bVar, byte b) {
        this.a = b;
        this.b = o2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o2b o2bVar = this.b;
        switch (b) {
            case 0:
                o2bVar.b();
                break;
            case 1:
                z2b z2bVar = o2bVar.a;
                if (!o2bVar.u) {
                    o2bVar.v = false;
                    if (o2bVar.o) {
                        o2bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - o2bVar.m) / 1000.0f, 0.25f);
                        float f = o2bVar.n + min;
                        o2bVar.n = f;
                        float f2 = o2bVar.j.f(f > am.U1(0.1f, 1.0f, o2bVar.t), min);
                        float f3 = o2bVar.k.f(o2bVar.n > am.U1(0.1f, 1.0f, o2bVar.t), min);
                        float f4 = o2bVar.i.f(o2bVar.j.b(0.5f), min);
                        float f5 = o2bVar.h.f(o2bVar.j.b(0.5f) && o2bVar.i.b(0.5f), min);
                        o2bVar.m = currentTimeMillis;
                        if (o2bVar.j.c() && o2bVar.i.c() && o2bVar.h.c() && !o2bVar.p) {
                            o2bVar.p = true;
                            am.f3(new i2b(o2bVar, (byte) 2));
                        }
                        if (o2bVar.j.c() && o2bVar.i.c() && o2bVar.h.b(0.25f) && !o2bVar.q) {
                            o2bVar.q = true;
                            am.f3(new i2b(o2bVar, (byte) 3));
                        }
                        t2b t2bVar = o2bVar.b;
                        if (t2bVar != null) {
                            k2b k2bVar = o2bVar.h;
                            j2b j2bVar = k2bVar.b;
                            float f6 = k2bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            j2b j2bVar2 = k2bVar.i;
                            boolean z = j2bVar == j2bVar2;
                            j2b j2bVar3 = k2bVar.c;
                            boolean z2 = j2bVar3 == j2bVar2;
                            j2b j2bVar4 = k2bVar.d;
                            t2bVar.a(j2bVar, f7, z, j2bVar3, f6, z2, j2bVar4, f6 + 1.0f, j2bVar4 == j2bVar2);
                        }
                        t2b t2bVar2 = o2bVar.c;
                        if (t2bVar2 != null) {
                            k2b k2bVar2 = o2bVar.i;
                            j2b j2bVar5 = k2bVar2.b;
                            float f8 = k2bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            j2b j2bVar6 = k2bVar2.i;
                            boolean z3 = j2bVar5 == j2bVar6;
                            j2b j2bVar7 = k2bVar2.c;
                            boolean z4 = j2bVar7 == j2bVar6;
                            j2b j2bVar8 = k2bVar2.d;
                            t2bVar2.a(j2bVar5, f9, z3, j2bVar7, f8, z4, j2bVar8, f8 + 1.0f, j2bVar8 == j2bVar6);
                        }
                        t2b t2bVar3 = o2bVar.d;
                        if (t2bVar3 != null) {
                            k2b k2bVar3 = o2bVar.k;
                            j2b j2bVar9 = k2bVar3.b;
                            float f10 = k2bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            j2b j2bVar10 = k2bVar3.i;
                            boolean z5 = j2bVar9 == j2bVar10;
                            j2b j2bVar11 = k2bVar3.c;
                            boolean z6 = j2bVar11 == j2bVar10;
                            j2b j2bVar12 = k2bVar3.d;
                            t2bVar3.a(j2bVar9, f11, z5, j2bVar11, f10, z6, j2bVar12, f10 + 1.0f, j2bVar12 == j2bVar10);
                        }
                        z2bVar.g(0, ((n2b) o2bVar.i.c).c, true);
                        r2b r2bVar = z2bVar.c;
                        k2b k2bVar4 = o2bVar.h;
                        j2b j2bVar13 = k2bVar4.b;
                        m2b m2bVar = (m2b) j2bVar13;
                        float f12 = k2bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        j2b j2bVar14 = k2bVar4.i;
                        boolean z7 = j2bVar13 == j2bVar14;
                        j2b j2bVar15 = k2bVar4.c;
                        m2b m2bVar2 = (m2b) j2bVar15;
                        boolean z8 = j2bVar15 == j2bVar14;
                        j2b j2bVar16 = k2bVar4.d;
                        m2b m2bVar3 = (m2b) j2bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = j2bVar16 == j2bVar14;
                        k2b k2bVar5 = o2bVar.j;
                        l2b l2bVar = (l2b) k2bVar5.b;
                        float f15 = k2bVar5.e - f2;
                        l2b l2bVar2 = (l2b) k2bVar5.c;
                        l2b l2bVar3 = (l2b) k2bVar5.d;
                        r2bVar.a = m2bVar;
                        r2bVar.b = m2bVar2;
                        r2bVar.c = m2bVar3;
                        r2bVar.d = f13;
                        r2bVar.e = f12;
                        r2bVar.f = f14;
                        r2bVar.h = z7;
                        r2bVar.n = z8;
                        r2bVar.r = z9;
                        r2bVar.s = l2bVar;
                        r2bVar.w = l2bVar2;
                        r2bVar.x = l2bVar3;
                        r2bVar.y = f15 - 1.0f;
                        r2bVar.E = f15;
                        r2bVar.F = f15 + 1.0f;
                        r2bVar.invalidate();
                        o2bVar.u = false;
                        o2bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                o2bVar.o = false;
                o2bVar.a.c.c();
                nza nzaVar = o2bVar.r;
                if (nzaVar != null) {
                    nzaVar.run();
                    break;
                }
                break;
            default:
                nza nzaVar2 = o2bVar.s;
                if (nzaVar2 != null) {
                    nzaVar2.run();
                    break;
                }
                break;
        }
    }
}
