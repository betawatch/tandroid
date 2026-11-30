// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wwa b;

    public /* synthetic */ qwa(wwa wwaVar, byte b) {
        this.a = b;
        this.b = wwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wwa wwaVar = this.b;
        switch (b) {
            case 0:
                wwaVar.b();
                break;
            case 1:
                gxa gxaVar = wwaVar.a;
                if (!wwaVar.u) {
                    wwaVar.v = false;
                    if (wwaVar.o) {
                        wwaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - wwaVar.m) / 1000.0f, 0.25f);
                        float f = wwaVar.n + min;
                        wwaVar.n = f;
                        float f2 = wwaVar.j.f(f > gl.S1(0.1f, 1.0f, wwaVar.t), min);
                        float f3 = wwaVar.k.f(wwaVar.n > gl.S1(0.1f, 1.0f, wwaVar.t), min);
                        float f4 = wwaVar.i.f(wwaVar.j.b(0.5f), min);
                        float f5 = wwaVar.h.f(wwaVar.j.b(0.5f) && wwaVar.i.b(0.5f), min);
                        wwaVar.m = currentTimeMillis;
                        if (wwaVar.j.c() && wwaVar.i.c() && wwaVar.h.c() && !wwaVar.p) {
                            wwaVar.p = true;
                            gl.d3(new qwa(wwaVar, (byte) 2));
                        }
                        if (wwaVar.j.c() && wwaVar.i.c() && wwaVar.h.b(0.25f) && !wwaVar.q) {
                            wwaVar.q = true;
                            gl.d3(new qwa(wwaVar, (byte) 3));
                        }
                        bxa bxaVar = wwaVar.b;
                        if (bxaVar != null) {
                            swa swaVar = wwaVar.h;
                            rwa rwaVar = swaVar.b;
                            float f6 = swaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            rwa rwaVar2 = swaVar.i;
                            boolean z = rwaVar == rwaVar2;
                            rwa rwaVar3 = swaVar.c;
                            boolean z2 = rwaVar3 == rwaVar2;
                            rwa rwaVar4 = swaVar.d;
                            bxaVar.a(rwaVar, f7, z, rwaVar3, f6, z2, rwaVar4, f6 + 1.0f, rwaVar4 == rwaVar2);
                        }
                        bxa bxaVar2 = wwaVar.c;
                        if (bxaVar2 != null) {
                            swa swaVar2 = wwaVar.i;
                            rwa rwaVar5 = swaVar2.b;
                            float f8 = swaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            rwa rwaVar6 = swaVar2.i;
                            boolean z3 = rwaVar5 == rwaVar6;
                            rwa rwaVar7 = swaVar2.c;
                            boolean z4 = rwaVar7 == rwaVar6;
                            rwa rwaVar8 = swaVar2.d;
                            bxaVar2.a(rwaVar5, f9, z3, rwaVar7, f8, z4, rwaVar8, f8 + 1.0f, rwaVar8 == rwaVar6);
                        }
                        bxa bxaVar3 = wwaVar.d;
                        if (bxaVar3 != null) {
                            swa swaVar3 = wwaVar.k;
                            rwa rwaVar9 = swaVar3.b;
                            float f10 = swaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            rwa rwaVar10 = swaVar3.i;
                            boolean z5 = rwaVar9 == rwaVar10;
                            rwa rwaVar11 = swaVar3.c;
                            boolean z6 = rwaVar11 == rwaVar10;
                            rwa rwaVar12 = swaVar3.d;
                            bxaVar3.a(rwaVar9, f11, z5, rwaVar11, f10, z6, rwaVar12, f10 + 1.0f, rwaVar12 == rwaVar10);
                        }
                        gxaVar.g(0, ((vwa) wwaVar.i.c).c, true);
                        zwa zwaVar = gxaVar.c;
                        swa swaVar4 = wwaVar.h;
                        rwa rwaVar13 = swaVar4.b;
                        uwa uwaVar = (uwa) rwaVar13;
                        float f12 = swaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        rwa rwaVar14 = swaVar4.i;
                        boolean z7 = rwaVar13 == rwaVar14;
                        rwa rwaVar15 = swaVar4.c;
                        uwa uwaVar2 = (uwa) rwaVar15;
                        boolean z8 = rwaVar15 == rwaVar14;
                        rwa rwaVar16 = swaVar4.d;
                        uwa uwaVar3 = (uwa) rwaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = rwaVar16 == rwaVar14;
                        swa swaVar5 = wwaVar.j;
                        twa twaVar = (twa) swaVar5.b;
                        float f15 = swaVar5.e - f2;
                        twa twaVar2 = (twa) swaVar5.c;
                        twa twaVar3 = (twa) swaVar5.d;
                        zwaVar.a = uwaVar;
                        zwaVar.b = uwaVar2;
                        zwaVar.c = uwaVar3;
                        zwaVar.d = f13;
                        zwaVar.e = f12;
                        zwaVar.f = f14;
                        zwaVar.h = z7;
                        zwaVar.n = z8;
                        zwaVar.r = z9;
                        zwaVar.s = twaVar;
                        zwaVar.w = twaVar2;
                        zwaVar.x = twaVar3;
                        zwaVar.y = f15 - 1.0f;
                        zwaVar.E = f15;
                        zwaVar.F = f15 + 1.0f;
                        zwaVar.invalidate();
                        wwaVar.u = false;
                        wwaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                wwaVar.o = false;
                wwaVar.a.c.c();
                vta vtaVar = wwaVar.r;
                if (vtaVar != null) {
                    vtaVar.run();
                    break;
                }
                break;
            default:
                vta vtaVar2 = wwaVar.s;
                if (vtaVar2 != null) {
                    vtaVar2.run();
                    break;
                }
                break;
        }
    }
}
