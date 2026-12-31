// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lxa b;

    public /* synthetic */ fxa(lxa lxaVar, byte b) {
        this.a = b;
        this.b = lxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lxa lxaVar = this.b;
        switch (b) {
            case 0:
                lxaVar.b();
                break;
            case 1:
                vxa vxaVar = lxaVar.a;
                if (!lxaVar.u) {
                    lxaVar.v = false;
                    if (lxaVar.o) {
                        lxaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - lxaVar.m) / 1000.0f, 0.25f);
                        float f = lxaVar.n + min;
                        lxaVar.n = f;
                        float f2 = lxaVar.j.f(f > pm.V1(0.1f, 1.0f, lxaVar.t), min);
                        float f3 = lxaVar.k.f(lxaVar.n > pm.V1(0.1f, 1.0f, lxaVar.t), min);
                        float f4 = lxaVar.i.f(lxaVar.j.b(0.5f), min);
                        float f5 = lxaVar.h.f(lxaVar.j.b(0.5f) && lxaVar.i.b(0.5f), min);
                        lxaVar.m = currentTimeMillis;
                        if (lxaVar.j.c() && lxaVar.i.c() && lxaVar.h.c() && !lxaVar.p) {
                            lxaVar.p = true;
                            pm.h3(new fxa(lxaVar, (byte) 2));
                        }
                        if (lxaVar.j.c() && lxaVar.i.c() && lxaVar.h.b(0.25f) && !lxaVar.q) {
                            lxaVar.q = true;
                            pm.h3(new fxa(lxaVar, (byte) 3));
                        }
                        qxa qxaVar = lxaVar.b;
                        if (qxaVar != null) {
                            hxa hxaVar = lxaVar.h;
                            gxa gxaVar = hxaVar.b;
                            float f6 = hxaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            gxa gxaVar2 = hxaVar.i;
                            boolean z = gxaVar == gxaVar2;
                            gxa gxaVar3 = hxaVar.c;
                            boolean z2 = gxaVar3 == gxaVar2;
                            gxa gxaVar4 = hxaVar.d;
                            qxaVar.a(gxaVar, f7, z, gxaVar3, f6, z2, gxaVar4, f6 + 1.0f, gxaVar4 == gxaVar2);
                        }
                        qxa qxaVar2 = lxaVar.c;
                        if (qxaVar2 != null) {
                            hxa hxaVar2 = lxaVar.i;
                            gxa gxaVar5 = hxaVar2.b;
                            float f8 = hxaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            gxa gxaVar6 = hxaVar2.i;
                            boolean z3 = gxaVar5 == gxaVar6;
                            gxa gxaVar7 = hxaVar2.c;
                            boolean z4 = gxaVar7 == gxaVar6;
                            gxa gxaVar8 = hxaVar2.d;
                            qxaVar2.a(gxaVar5, f9, z3, gxaVar7, f8, z4, gxaVar8, f8 + 1.0f, gxaVar8 == gxaVar6);
                        }
                        qxa qxaVar3 = lxaVar.d;
                        if (qxaVar3 != null) {
                            hxa hxaVar3 = lxaVar.k;
                            gxa gxaVar9 = hxaVar3.b;
                            float f10 = hxaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            gxa gxaVar10 = hxaVar3.i;
                            boolean z5 = gxaVar9 == gxaVar10;
                            gxa gxaVar11 = hxaVar3.c;
                            boolean z6 = gxaVar11 == gxaVar10;
                            gxa gxaVar12 = hxaVar3.d;
                            qxaVar3.a(gxaVar9, f11, z5, gxaVar11, f10, z6, gxaVar12, f10 + 1.0f, gxaVar12 == gxaVar10);
                        }
                        vxaVar.g(0, ((kxa) lxaVar.i.c).c, true);
                        oxa oxaVar = vxaVar.c;
                        hxa hxaVar4 = lxaVar.h;
                        gxa gxaVar13 = hxaVar4.b;
                        jxa jxaVar = (jxa) gxaVar13;
                        float f12 = hxaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        gxa gxaVar14 = hxaVar4.i;
                        boolean z7 = gxaVar13 == gxaVar14;
                        gxa gxaVar15 = hxaVar4.c;
                        jxa jxaVar2 = (jxa) gxaVar15;
                        boolean z8 = gxaVar15 == gxaVar14;
                        gxa gxaVar16 = hxaVar4.d;
                        jxa jxaVar3 = (jxa) gxaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = gxaVar16 == gxaVar14;
                        hxa hxaVar5 = lxaVar.j;
                        ixa ixaVar = (ixa) hxaVar5.b;
                        float f15 = hxaVar5.e - f2;
                        ixa ixaVar2 = (ixa) hxaVar5.c;
                        ixa ixaVar3 = (ixa) hxaVar5.d;
                        oxaVar.a = jxaVar;
                        oxaVar.b = jxaVar2;
                        oxaVar.c = jxaVar3;
                        oxaVar.d = f13;
                        oxaVar.e = f12;
                        oxaVar.f = f14;
                        oxaVar.h = z7;
                        oxaVar.n = z8;
                        oxaVar.r = z9;
                        oxaVar.s = ixaVar;
                        oxaVar.w = ixaVar2;
                        oxaVar.x = ixaVar3;
                        oxaVar.y = f15 - 1.0f;
                        oxaVar.H = f15;
                        oxaVar.I = f15 + 1.0f;
                        oxaVar.invalidate();
                        lxaVar.u = false;
                        lxaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                lxaVar.o = false;
                lxaVar.a.c.c();
                bwa bwaVar = lxaVar.r;
                if (bwaVar != null) {
                    bwaVar.run();
                    break;
                }
                break;
            default:
                bwa bwaVar2 = lxaVar.s;
                if (bwaVar2 != null) {
                    bwaVar2.run();
                    break;
                }
                break;
        }
    }
}
