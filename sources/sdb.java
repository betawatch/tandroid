// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ydb b;

    public /* synthetic */ sdb(ydb ydbVar, byte b) {
        this.a = b;
        this.b = ydbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ydb ydbVar = this.b;
        switch (b) {
            case 0:
                ydbVar.b();
                break;
            case 1:
                ieb iebVar = ydbVar.a;
                if (!ydbVar.u) {
                    ydbVar.v = false;
                    if (ydbVar.o) {
                        ydbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - ydbVar.m) / 1000.0f, 0.25f);
                        float f = ydbVar.n + min;
                        ydbVar.n = f;
                        float f2 = ydbVar.j.f(f > cn.V1(0.1f, 1.0f, ydbVar.t), min);
                        float f3 = ydbVar.k.f(ydbVar.n > cn.V1(0.1f, 1.0f, ydbVar.t), min);
                        float f4 = ydbVar.i.f(ydbVar.j.b(0.5f), min);
                        float f5 = ydbVar.h.f(ydbVar.j.b(0.5f) && ydbVar.i.b(0.5f), min);
                        ydbVar.m = currentTimeMillis;
                        if (ydbVar.j.c() && ydbVar.i.c() && ydbVar.h.c() && !ydbVar.p) {
                            ydbVar.p = true;
                            cn.g3(new sdb(ydbVar, (byte) 2));
                        }
                        if (ydbVar.j.c() && ydbVar.i.c() && ydbVar.h.b(0.25f) && !ydbVar.q) {
                            ydbVar.q = true;
                            cn.g3(new sdb(ydbVar, (byte) 3));
                        }
                        deb debVar = ydbVar.b;
                        if (debVar != null) {
                            udb udbVar = ydbVar.h;
                            tdb tdbVar = udbVar.b;
                            float f6 = udbVar.e - f5;
                            float f7 = f6 - 1.0f;
                            tdb tdbVar2 = udbVar.i;
                            boolean z = tdbVar == tdbVar2;
                            tdb tdbVar3 = udbVar.c;
                            boolean z2 = tdbVar3 == tdbVar2;
                            tdb tdbVar4 = udbVar.d;
                            debVar.a(tdbVar, f7, z, tdbVar3, f6, z2, tdbVar4, f6 + 1.0f, tdbVar4 == tdbVar2);
                        }
                        deb debVar2 = ydbVar.c;
                        if (debVar2 != null) {
                            udb udbVar2 = ydbVar.i;
                            tdb tdbVar5 = udbVar2.b;
                            float f8 = udbVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            tdb tdbVar6 = udbVar2.i;
                            boolean z3 = tdbVar5 == tdbVar6;
                            tdb tdbVar7 = udbVar2.c;
                            boolean z4 = tdbVar7 == tdbVar6;
                            tdb tdbVar8 = udbVar2.d;
                            debVar2.a(tdbVar5, f9, z3, tdbVar7, f8, z4, tdbVar8, f8 + 1.0f, tdbVar8 == tdbVar6);
                        }
                        deb debVar3 = ydbVar.d;
                        if (debVar3 != null) {
                            udb udbVar3 = ydbVar.k;
                            tdb tdbVar9 = udbVar3.b;
                            float f10 = udbVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            tdb tdbVar10 = udbVar3.i;
                            boolean z5 = tdbVar9 == tdbVar10;
                            tdb tdbVar11 = udbVar3.c;
                            boolean z6 = tdbVar11 == tdbVar10;
                            tdb tdbVar12 = udbVar3.d;
                            debVar3.a(tdbVar9, f11, z5, tdbVar11, f10, z6, tdbVar12, f10 + 1.0f, tdbVar12 == tdbVar10);
                        }
                        iebVar.g(0, ((xdb) ydbVar.i.c).c, true);
                        beb bebVar = iebVar.c;
                        udb udbVar4 = ydbVar.h;
                        tdb tdbVar13 = udbVar4.b;
                        wdb wdbVar = (wdb) tdbVar13;
                        float f12 = udbVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        tdb tdbVar14 = udbVar4.i;
                        boolean z7 = tdbVar13 == tdbVar14;
                        tdb tdbVar15 = udbVar4.c;
                        wdb wdbVar2 = (wdb) tdbVar15;
                        boolean z8 = tdbVar15 == tdbVar14;
                        tdb tdbVar16 = udbVar4.d;
                        wdb wdbVar3 = (wdb) tdbVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = tdbVar16 == tdbVar14;
                        udb udbVar5 = ydbVar.j;
                        vdb vdbVar = (vdb) udbVar5.b;
                        float f15 = udbVar5.e - f2;
                        vdb vdbVar2 = (vdb) udbVar5.c;
                        vdb vdbVar3 = (vdb) udbVar5.d;
                        bebVar.a = wdbVar;
                        bebVar.b = wdbVar2;
                        bebVar.c = wdbVar3;
                        bebVar.d = f13;
                        bebVar.e = f12;
                        bebVar.f = f14;
                        bebVar.h = z7;
                        bebVar.n = z8;
                        bebVar.r = z9;
                        bebVar.s = vdbVar;
                        bebVar.w = vdbVar2;
                        bebVar.x = vdbVar3;
                        bebVar.y = f15 - 1.0f;
                        bebVar.H = f15;
                        bebVar.I = f15 + 1.0f;
                        bebVar.invalidate();
                        ydbVar.u = false;
                        ydbVar.b();
                        break;
                    }
                }
                break;
            case 2:
                ydbVar.o = false;
                ydbVar.a.c.c();
                tab tabVar = ydbVar.r;
                if (tabVar != null) {
                    tabVar.run();
                    break;
                }
                break;
            default:
                tab tabVar2 = ydbVar.s;
                if (tabVar2 != null) {
                    tabVar2.run();
                    break;
                }
                break;
        }
    }
}
