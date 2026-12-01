// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iza b;

    public /* synthetic */ cza(iza izaVar, byte b) {
        this.a = b;
        this.b = izaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iza izaVar = this.b;
        switch (b) {
            case 0:
                izaVar.b();
                break;
            case 1:
                sza szaVar = izaVar.a;
                if (!izaVar.u) {
                    izaVar.v = false;
                    if (izaVar.o) {
                        izaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - izaVar.m) / 1000.0f, 0.25f);
                        float f = izaVar.n + min;
                        izaVar.n = f;
                        float f2 = izaVar.j.f(f > gl.S1(0.1f, 1.0f, izaVar.t), min);
                        float f3 = izaVar.k.f(izaVar.n > gl.S1(0.1f, 1.0f, izaVar.t), min);
                        float f4 = izaVar.i.f(izaVar.j.b(0.5f), min);
                        float f5 = izaVar.h.f(izaVar.j.b(0.5f) && izaVar.i.b(0.5f), min);
                        izaVar.m = currentTimeMillis;
                        if (izaVar.j.c() && izaVar.i.c() && izaVar.h.c() && !izaVar.p) {
                            izaVar.p = true;
                            gl.d3(new cza(izaVar, (byte) 2));
                        }
                        if (izaVar.j.c() && izaVar.i.c() && izaVar.h.b(0.25f) && !izaVar.q) {
                            izaVar.q = true;
                            gl.d3(new cza(izaVar, (byte) 3));
                        }
                        nza nzaVar = izaVar.b;
                        if (nzaVar != null) {
                            eza ezaVar = izaVar.h;
                            dza dzaVar = ezaVar.b;
                            float f6 = ezaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            dza dzaVar2 = ezaVar.i;
                            boolean z = dzaVar == dzaVar2;
                            dza dzaVar3 = ezaVar.c;
                            boolean z2 = dzaVar3 == dzaVar2;
                            dza dzaVar4 = ezaVar.d;
                            nzaVar.a(dzaVar, f7, z, dzaVar3, f6, z2, dzaVar4, f6 + 1.0f, dzaVar4 == dzaVar2);
                        }
                        nza nzaVar2 = izaVar.c;
                        if (nzaVar2 != null) {
                            eza ezaVar2 = izaVar.i;
                            dza dzaVar5 = ezaVar2.b;
                            float f8 = ezaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            dza dzaVar6 = ezaVar2.i;
                            boolean z3 = dzaVar5 == dzaVar6;
                            dza dzaVar7 = ezaVar2.c;
                            boolean z4 = dzaVar7 == dzaVar6;
                            dza dzaVar8 = ezaVar2.d;
                            nzaVar2.a(dzaVar5, f9, z3, dzaVar7, f8, z4, dzaVar8, f8 + 1.0f, dzaVar8 == dzaVar6);
                        }
                        nza nzaVar3 = izaVar.d;
                        if (nzaVar3 != null) {
                            eza ezaVar3 = izaVar.k;
                            dza dzaVar9 = ezaVar3.b;
                            float f10 = ezaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            dza dzaVar10 = ezaVar3.i;
                            boolean z5 = dzaVar9 == dzaVar10;
                            dza dzaVar11 = ezaVar3.c;
                            boolean z6 = dzaVar11 == dzaVar10;
                            dza dzaVar12 = ezaVar3.d;
                            nzaVar3.a(dzaVar9, f11, z5, dzaVar11, f10, z6, dzaVar12, f10 + 1.0f, dzaVar12 == dzaVar10);
                        }
                        szaVar.g(0, ((hza) izaVar.i.c).c, true);
                        lza lzaVar = szaVar.c;
                        eza ezaVar4 = izaVar.h;
                        dza dzaVar13 = ezaVar4.b;
                        gza gzaVar = (gza) dzaVar13;
                        float f12 = ezaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        dza dzaVar14 = ezaVar4.i;
                        boolean z7 = dzaVar13 == dzaVar14;
                        dza dzaVar15 = ezaVar4.c;
                        gza gzaVar2 = (gza) dzaVar15;
                        boolean z8 = dzaVar15 == dzaVar14;
                        dza dzaVar16 = ezaVar4.d;
                        gza gzaVar3 = (gza) dzaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = dzaVar16 == dzaVar14;
                        eza ezaVar5 = izaVar.j;
                        fza fzaVar = (fza) ezaVar5.b;
                        float f15 = ezaVar5.e - f2;
                        fza fzaVar2 = (fza) ezaVar5.c;
                        fza fzaVar3 = (fza) ezaVar5.d;
                        lzaVar.a = gzaVar;
                        lzaVar.b = gzaVar2;
                        lzaVar.c = gzaVar3;
                        lzaVar.d = f13;
                        lzaVar.e = f12;
                        lzaVar.f = f14;
                        lzaVar.h = z7;
                        lzaVar.n = z8;
                        lzaVar.r = z9;
                        lzaVar.s = fzaVar;
                        lzaVar.w = fzaVar2;
                        lzaVar.x = fzaVar3;
                        lzaVar.y = f15 - 1.0f;
                        lzaVar.E = f15;
                        lzaVar.F = f15 + 1.0f;
                        lzaVar.invalidate();
                        izaVar.u = false;
                        izaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                izaVar.o = false;
                izaVar.a.c.c();
                hwa hwaVar = izaVar.r;
                if (hwaVar != null) {
                    hwaVar.run();
                    break;
                }
                break;
            default:
                hwa hwaVar2 = izaVar.s;
                if (hwaVar2 != null) {
                    hwaVar2.run();
                    break;
                }
                break;
        }
    }
}
