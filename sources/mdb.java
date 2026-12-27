// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sdb b;

    public /* synthetic */ mdb(sdb sdbVar, byte b) {
        this.a = b;
        this.b = sdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                sdbVar.b();
                break;
            case 1:
                ceb cebVar = sdbVar.a;
                if (!sdbVar.u) {
                    sdbVar.v = false;
                    if (sdbVar.o) {
                        sdbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - sdbVar.m) / 1000.0f, 0.25f);
                        float f = sdbVar.n + min;
                        sdbVar.n = f;
                        float f2 = sdbVar.j.f(f > an.V1(0.1f, 1.0f, sdbVar.t), min);
                        float f3 = sdbVar.k.f(sdbVar.n > an.V1(0.1f, 1.0f, sdbVar.t), min);
                        float f4 = sdbVar.i.f(sdbVar.j.b(0.5f), min);
                        float f5 = sdbVar.h.f(sdbVar.j.b(0.5f) && sdbVar.i.b(0.5f), min);
                        sdbVar.m = currentTimeMillis;
                        if (sdbVar.j.c() && sdbVar.i.c() && sdbVar.h.c() && !sdbVar.p) {
                            sdbVar.p = true;
                            an.h3(new mdb(sdbVar, (byte) 2));
                        }
                        if (sdbVar.j.c() && sdbVar.i.c() && sdbVar.h.b(0.25f) && !sdbVar.q) {
                            sdbVar.q = true;
                            an.h3(new mdb(sdbVar, (byte) 3));
                        }
                        xdb xdbVar = sdbVar.b;
                        if (xdbVar != null) {
                            odb odbVar = sdbVar.h;
                            ndb ndbVar = odbVar.b;
                            float f6 = odbVar.e - f5;
                            float f7 = f6 - 1.0f;
                            ndb ndbVar2 = odbVar.i;
                            boolean z = ndbVar == ndbVar2;
                            ndb ndbVar3 = odbVar.c;
                            boolean z2 = ndbVar3 == ndbVar2;
                            ndb ndbVar4 = odbVar.d;
                            xdbVar.a(ndbVar, f7, z, ndbVar3, f6, z2, ndbVar4, f6 + 1.0f, ndbVar4 == ndbVar2);
                        }
                        xdb xdbVar2 = sdbVar.c;
                        if (xdbVar2 != null) {
                            odb odbVar2 = sdbVar.i;
                            ndb ndbVar5 = odbVar2.b;
                            float f8 = odbVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            ndb ndbVar6 = odbVar2.i;
                            boolean z3 = ndbVar5 == ndbVar6;
                            ndb ndbVar7 = odbVar2.c;
                            boolean z4 = ndbVar7 == ndbVar6;
                            ndb ndbVar8 = odbVar2.d;
                            xdbVar2.a(ndbVar5, f9, z3, ndbVar7, f8, z4, ndbVar8, f8 + 1.0f, ndbVar8 == ndbVar6);
                        }
                        xdb xdbVar3 = sdbVar.d;
                        if (xdbVar3 != null) {
                            odb odbVar3 = sdbVar.k;
                            ndb ndbVar9 = odbVar3.b;
                            float f10 = odbVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            ndb ndbVar10 = odbVar3.i;
                            boolean z5 = ndbVar9 == ndbVar10;
                            ndb ndbVar11 = odbVar3.c;
                            boolean z6 = ndbVar11 == ndbVar10;
                            ndb ndbVar12 = odbVar3.d;
                            xdbVar3.a(ndbVar9, f11, z5, ndbVar11, f10, z6, ndbVar12, f10 + 1.0f, ndbVar12 == ndbVar10);
                        }
                        cebVar.g(0, ((rdb) sdbVar.i.c).c, true);
                        vdb vdbVar = cebVar.c;
                        odb odbVar4 = sdbVar.h;
                        ndb ndbVar13 = odbVar4.b;
                        qdb qdbVar = (qdb) ndbVar13;
                        float f12 = odbVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        ndb ndbVar14 = odbVar4.i;
                        boolean z7 = ndbVar13 == ndbVar14;
                        ndb ndbVar15 = odbVar4.c;
                        qdb qdbVar2 = (qdb) ndbVar15;
                        boolean z8 = ndbVar15 == ndbVar14;
                        ndb ndbVar16 = odbVar4.d;
                        qdb qdbVar3 = (qdb) ndbVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = ndbVar16 == ndbVar14;
                        odb odbVar5 = sdbVar.j;
                        pdb pdbVar = (pdb) odbVar5.b;
                        float f15 = odbVar5.e - f2;
                        pdb pdbVar2 = (pdb) odbVar5.c;
                        pdb pdbVar3 = (pdb) odbVar5.d;
                        vdbVar.a = qdbVar;
                        vdbVar.b = qdbVar2;
                        vdbVar.c = qdbVar3;
                        vdbVar.d = f13;
                        vdbVar.e = f12;
                        vdbVar.f = f14;
                        vdbVar.h = z7;
                        vdbVar.n = z8;
                        vdbVar.r = z9;
                        vdbVar.s = pdbVar;
                        vdbVar.w = pdbVar2;
                        vdbVar.x = pdbVar3;
                        vdbVar.y = f15 - 1.0f;
                        vdbVar.H = f15;
                        vdbVar.I = f15 + 1.0f;
                        vdbVar.invalidate();
                        sdbVar.u = false;
                        sdbVar.b();
                        break;
                    }
                }
                break;
            case 2:
                sdbVar.o = false;
                sdbVar.a.c.c();
                mab mabVar = sdbVar.r;
                if (mabVar != null) {
                    mabVar.run();
                    break;
                }
                break;
            default:
                mab mabVar2 = sdbVar.s;
                if (mabVar2 != null) {
                    mabVar2.run();
                    break;
                }
                break;
        }
    }
}
