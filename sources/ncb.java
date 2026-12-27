// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ncb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcb b;

    public /* synthetic */ ncb(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.b();
                break;
            case 1:
                ddb ddbVar = tcbVar.a;
                if (!tcbVar.u) {
                    tcbVar.v = false;
                    if (tcbVar.o) {
                        tcbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - tcbVar.m) / 1000.0f, 0.25f);
                        float f = tcbVar.n + min;
                        tcbVar.n = f;
                        float f2 = tcbVar.j.f(f > an.V1(0.1f, 1.0f, tcbVar.t), min);
                        float f3 = tcbVar.k.f(tcbVar.n > an.V1(0.1f, 1.0f, tcbVar.t), min);
                        float f4 = tcbVar.i.f(tcbVar.j.b(0.5f), min);
                        float f5 = tcbVar.h.f(tcbVar.j.b(0.5f) && tcbVar.i.b(0.5f), min);
                        tcbVar.m = currentTimeMillis;
                        if (tcbVar.j.c() && tcbVar.i.c() && tcbVar.h.c() && !tcbVar.p) {
                            tcbVar.p = true;
                            an.h3(new ncb(tcbVar, (byte) 2));
                        }
                        if (tcbVar.j.c() && tcbVar.i.c() && tcbVar.h.b(0.25f) && !tcbVar.q) {
                            tcbVar.q = true;
                            an.h3(new ncb(tcbVar, (byte) 3));
                        }
                        ycb ycbVar = tcbVar.b;
                        if (ycbVar != null) {
                            pcb pcbVar = tcbVar.h;
                            ocb ocbVar = pcbVar.b;
                            float f6 = pcbVar.e - f5;
                            float f7 = f6 - 1.0f;
                            ocb ocbVar2 = pcbVar.i;
                            boolean z = ocbVar == ocbVar2;
                            ocb ocbVar3 = pcbVar.c;
                            boolean z2 = ocbVar3 == ocbVar2;
                            ocb ocbVar4 = pcbVar.d;
                            ycbVar.a(ocbVar, f7, z, ocbVar3, f6, z2, ocbVar4, f6 + 1.0f, ocbVar4 == ocbVar2);
                        }
                        ycb ycbVar2 = tcbVar.c;
                        if (ycbVar2 != null) {
                            pcb pcbVar2 = tcbVar.i;
                            ocb ocbVar5 = pcbVar2.b;
                            float f8 = pcbVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            ocb ocbVar6 = pcbVar2.i;
                            boolean z3 = ocbVar5 == ocbVar6;
                            ocb ocbVar7 = pcbVar2.c;
                            boolean z4 = ocbVar7 == ocbVar6;
                            ocb ocbVar8 = pcbVar2.d;
                            ycbVar2.a(ocbVar5, f9, z3, ocbVar7, f8, z4, ocbVar8, f8 + 1.0f, ocbVar8 == ocbVar6);
                        }
                        ycb ycbVar3 = tcbVar.d;
                        if (ycbVar3 != null) {
                            pcb pcbVar3 = tcbVar.k;
                            ocb ocbVar9 = pcbVar3.b;
                            float f10 = pcbVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            ocb ocbVar10 = pcbVar3.i;
                            boolean z5 = ocbVar9 == ocbVar10;
                            ocb ocbVar11 = pcbVar3.c;
                            boolean z6 = ocbVar11 == ocbVar10;
                            ocb ocbVar12 = pcbVar3.d;
                            ycbVar3.a(ocbVar9, f11, z5, ocbVar11, f10, z6, ocbVar12, f10 + 1.0f, ocbVar12 == ocbVar10);
                        }
                        ddbVar.g(0, ((scb) tcbVar.i.c).c, true);
                        wcb wcbVar = ddbVar.c;
                        pcb pcbVar4 = tcbVar.h;
                        ocb ocbVar13 = pcbVar4.b;
                        rcb rcbVar = (rcb) ocbVar13;
                        float f12 = pcbVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        ocb ocbVar14 = pcbVar4.i;
                        boolean z7 = ocbVar13 == ocbVar14;
                        ocb ocbVar15 = pcbVar4.c;
                        rcb rcbVar2 = (rcb) ocbVar15;
                        boolean z8 = ocbVar15 == ocbVar14;
                        ocb ocbVar16 = pcbVar4.d;
                        rcb rcbVar3 = (rcb) ocbVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = ocbVar16 == ocbVar14;
                        pcb pcbVar5 = tcbVar.j;
                        qcb qcbVar = (qcb) pcbVar5.b;
                        float f15 = pcbVar5.e - f2;
                        qcb qcbVar2 = (qcb) pcbVar5.c;
                        qcb qcbVar3 = (qcb) pcbVar5.d;
                        wcbVar.a = rcbVar;
                        wcbVar.b = rcbVar2;
                        wcbVar.c = rcbVar3;
                        wcbVar.d = f13;
                        wcbVar.e = f12;
                        wcbVar.f = f14;
                        wcbVar.h = z7;
                        wcbVar.n = z8;
                        wcbVar.r = z9;
                        wcbVar.s = qcbVar;
                        wcbVar.w = qcbVar2;
                        wcbVar.x = qcbVar3;
                        wcbVar.y = f15 - 1.0f;
                        wcbVar.H = f15;
                        wcbVar.I = f15 + 1.0f;
                        wcbVar.invalidate();
                        tcbVar.u = false;
                        tcbVar.b();
                        break;
                    }
                }
                break;
            case 2:
                tcbVar.o = false;
                tcbVar.a.c.c();
                n9b n9bVar = tcbVar.r;
                if (n9bVar != null) {
                    n9bVar.run();
                    break;
                }
                break;
            default:
                n9b n9bVar2 = tcbVar.s;
                if (n9bVar2 != null) {
                    n9bVar2.run();
                    break;
                }
                break;
        }
    }
}
