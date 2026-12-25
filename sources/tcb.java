// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zcb b;

    public /* synthetic */ tcb(zcb zcbVar, byte b) {
        this.a = b;
        this.b = zcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zcb zcbVar = this.b;
        switch (b) {
            case 0:
                zcbVar.b();
                break;
            case 1:
                jdb jdbVar = zcbVar.a;
                if (!zcbVar.u) {
                    zcbVar.v = false;
                    if (zcbVar.o) {
                        zcbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - zcbVar.m) / 1000.0f, 0.25f);
                        float f = zcbVar.n + min;
                        zcbVar.n = f;
                        float f2 = zcbVar.j.f(f > cn.V1(0.1f, 1.0f, zcbVar.t), min);
                        float f3 = zcbVar.k.f(zcbVar.n > cn.V1(0.1f, 1.0f, zcbVar.t), min);
                        float f4 = zcbVar.i.f(zcbVar.j.b(0.5f), min);
                        float f5 = zcbVar.h.f(zcbVar.j.b(0.5f) && zcbVar.i.b(0.5f), min);
                        zcbVar.m = currentTimeMillis;
                        if (zcbVar.j.c() && zcbVar.i.c() && zcbVar.h.c() && !zcbVar.p) {
                            zcbVar.p = true;
                            cn.g3(new tcb(zcbVar, (byte) 2));
                        }
                        if (zcbVar.j.c() && zcbVar.i.c() && zcbVar.h.b(0.25f) && !zcbVar.q) {
                            zcbVar.q = true;
                            cn.g3(new tcb(zcbVar, (byte) 3));
                        }
                        edb edbVar = zcbVar.b;
                        if (edbVar != null) {
                            vcb vcbVar = zcbVar.h;
                            ucb ucbVar = vcbVar.b;
                            float f6 = vcbVar.e - f5;
                            float f7 = f6 - 1.0f;
                            ucb ucbVar2 = vcbVar.i;
                            boolean z = ucbVar == ucbVar2;
                            ucb ucbVar3 = vcbVar.c;
                            boolean z2 = ucbVar3 == ucbVar2;
                            ucb ucbVar4 = vcbVar.d;
                            edbVar.a(ucbVar, f7, z, ucbVar3, f6, z2, ucbVar4, f6 + 1.0f, ucbVar4 == ucbVar2);
                        }
                        edb edbVar2 = zcbVar.c;
                        if (edbVar2 != null) {
                            vcb vcbVar2 = zcbVar.i;
                            ucb ucbVar5 = vcbVar2.b;
                            float f8 = vcbVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            ucb ucbVar6 = vcbVar2.i;
                            boolean z3 = ucbVar5 == ucbVar6;
                            ucb ucbVar7 = vcbVar2.c;
                            boolean z4 = ucbVar7 == ucbVar6;
                            ucb ucbVar8 = vcbVar2.d;
                            edbVar2.a(ucbVar5, f9, z3, ucbVar7, f8, z4, ucbVar8, f8 + 1.0f, ucbVar8 == ucbVar6);
                        }
                        edb edbVar3 = zcbVar.d;
                        if (edbVar3 != null) {
                            vcb vcbVar3 = zcbVar.k;
                            ucb ucbVar9 = vcbVar3.b;
                            float f10 = vcbVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            ucb ucbVar10 = vcbVar3.i;
                            boolean z5 = ucbVar9 == ucbVar10;
                            ucb ucbVar11 = vcbVar3.c;
                            boolean z6 = ucbVar11 == ucbVar10;
                            ucb ucbVar12 = vcbVar3.d;
                            edbVar3.a(ucbVar9, f11, z5, ucbVar11, f10, z6, ucbVar12, f10 + 1.0f, ucbVar12 == ucbVar10);
                        }
                        jdbVar.g(0, ((ycb) zcbVar.i.c).c, true);
                        cdb cdbVar = jdbVar.c;
                        vcb vcbVar4 = zcbVar.h;
                        ucb ucbVar13 = vcbVar4.b;
                        xcb xcbVar = (xcb) ucbVar13;
                        float f12 = vcbVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        ucb ucbVar14 = vcbVar4.i;
                        boolean z7 = ucbVar13 == ucbVar14;
                        ucb ucbVar15 = vcbVar4.c;
                        xcb xcbVar2 = (xcb) ucbVar15;
                        boolean z8 = ucbVar15 == ucbVar14;
                        ucb ucbVar16 = vcbVar4.d;
                        xcb xcbVar3 = (xcb) ucbVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = ucbVar16 == ucbVar14;
                        vcb vcbVar5 = zcbVar.j;
                        wcb wcbVar = (wcb) vcbVar5.b;
                        float f15 = vcbVar5.e - f2;
                        wcb wcbVar2 = (wcb) vcbVar5.c;
                        wcb wcbVar3 = (wcb) vcbVar5.d;
                        cdbVar.a = xcbVar;
                        cdbVar.b = xcbVar2;
                        cdbVar.c = xcbVar3;
                        cdbVar.d = f13;
                        cdbVar.e = f12;
                        cdbVar.f = f14;
                        cdbVar.h = z7;
                        cdbVar.n = z8;
                        cdbVar.r = z9;
                        cdbVar.s = wcbVar;
                        cdbVar.w = wcbVar2;
                        cdbVar.x = wcbVar3;
                        cdbVar.y = f15 - 1.0f;
                        cdbVar.H = f15;
                        cdbVar.I = f15 + 1.0f;
                        cdbVar.invalidate();
                        zcbVar.u = false;
                        zcbVar.b();
                        break;
                    }
                }
                break;
            case 2:
                zcbVar.o = false;
                zcbVar.a.c.c();
                u9b u9bVar = zcbVar.r;
                if (u9bVar != null) {
                    u9bVar.run();
                    break;
                }
                break;
            default:
                u9b u9bVar2 = zcbVar.s;
                if (u9bVar2 != null) {
                    u9bVar2.run();
                    break;
                }
                break;
        }
    }
}
