// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jza b;

    public /* synthetic */ dza(jza jzaVar, byte b) {
        this.a = b;
        this.b = jzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jza jzaVar = this.b;
        switch (b) {
            case 0:
                jzaVar.b();
                break;
            case 1:
                tza tzaVar = jzaVar.a;
                if (!jzaVar.u) {
                    jzaVar.v = false;
                    if (jzaVar.o) {
                        jzaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - jzaVar.m) / 1000.0f, 0.25f);
                        float f = jzaVar.n + min;
                        jzaVar.n = f;
                        float f2 = jzaVar.j.f(f > gl.S1(0.1f, 1.0f, jzaVar.t), min);
                        float f3 = jzaVar.k.f(jzaVar.n > gl.S1(0.1f, 1.0f, jzaVar.t), min);
                        float f4 = jzaVar.i.f(jzaVar.j.b(0.5f), min);
                        float f5 = jzaVar.h.f(jzaVar.j.b(0.5f) && jzaVar.i.b(0.5f), min);
                        jzaVar.m = currentTimeMillis;
                        if (jzaVar.j.c() && jzaVar.i.c() && jzaVar.h.c() && !jzaVar.p) {
                            jzaVar.p = true;
                            gl.d3(new dza(jzaVar, (byte) 2));
                        }
                        if (jzaVar.j.c() && jzaVar.i.c() && jzaVar.h.b(0.25f) && !jzaVar.q) {
                            jzaVar.q = true;
                            gl.d3(new dza(jzaVar, (byte) 3));
                        }
                        oza ozaVar = jzaVar.b;
                        if (ozaVar != null) {
                            fza fzaVar = jzaVar.h;
                            eza ezaVar = fzaVar.b;
                            float f6 = fzaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            eza ezaVar2 = fzaVar.i;
                            boolean z = ezaVar == ezaVar2;
                            eza ezaVar3 = fzaVar.c;
                            boolean z2 = ezaVar3 == ezaVar2;
                            eza ezaVar4 = fzaVar.d;
                            ozaVar.a(ezaVar, f7, z, ezaVar3, f6, z2, ezaVar4, f6 + 1.0f, ezaVar4 == ezaVar2);
                        }
                        oza ozaVar2 = jzaVar.c;
                        if (ozaVar2 != null) {
                            fza fzaVar2 = jzaVar.i;
                            eza ezaVar5 = fzaVar2.b;
                            float f8 = fzaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            eza ezaVar6 = fzaVar2.i;
                            boolean z3 = ezaVar5 == ezaVar6;
                            eza ezaVar7 = fzaVar2.c;
                            boolean z4 = ezaVar7 == ezaVar6;
                            eza ezaVar8 = fzaVar2.d;
                            ozaVar2.a(ezaVar5, f9, z3, ezaVar7, f8, z4, ezaVar8, f8 + 1.0f, ezaVar8 == ezaVar6);
                        }
                        oza ozaVar3 = jzaVar.d;
                        if (ozaVar3 != null) {
                            fza fzaVar3 = jzaVar.k;
                            eza ezaVar9 = fzaVar3.b;
                            float f10 = fzaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            eza ezaVar10 = fzaVar3.i;
                            boolean z5 = ezaVar9 == ezaVar10;
                            eza ezaVar11 = fzaVar3.c;
                            boolean z6 = ezaVar11 == ezaVar10;
                            eza ezaVar12 = fzaVar3.d;
                            ozaVar3.a(ezaVar9, f11, z5, ezaVar11, f10, z6, ezaVar12, f10 + 1.0f, ezaVar12 == ezaVar10);
                        }
                        tzaVar.g(0, ((iza) jzaVar.i.c).c, true);
                        mza mzaVar = tzaVar.c;
                        fza fzaVar4 = jzaVar.h;
                        eza ezaVar13 = fzaVar4.b;
                        hza hzaVar = (hza) ezaVar13;
                        float f12 = fzaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        eza ezaVar14 = fzaVar4.i;
                        boolean z7 = ezaVar13 == ezaVar14;
                        eza ezaVar15 = fzaVar4.c;
                        hza hzaVar2 = (hza) ezaVar15;
                        boolean z8 = ezaVar15 == ezaVar14;
                        eza ezaVar16 = fzaVar4.d;
                        hza hzaVar3 = (hza) ezaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = ezaVar16 == ezaVar14;
                        fza fzaVar5 = jzaVar.j;
                        gza gzaVar = (gza) fzaVar5.b;
                        float f15 = fzaVar5.e - f2;
                        gza gzaVar2 = (gza) fzaVar5.c;
                        gza gzaVar3 = (gza) fzaVar5.d;
                        mzaVar.a = hzaVar;
                        mzaVar.b = hzaVar2;
                        mzaVar.c = hzaVar3;
                        mzaVar.d = f13;
                        mzaVar.e = f12;
                        mzaVar.f = f14;
                        mzaVar.h = z7;
                        mzaVar.n = z8;
                        mzaVar.r = z9;
                        mzaVar.s = gzaVar;
                        mzaVar.w = gzaVar2;
                        mzaVar.x = gzaVar3;
                        mzaVar.y = f15 - 1.0f;
                        mzaVar.E = f15;
                        mzaVar.F = f15 + 1.0f;
                        mzaVar.invalidate();
                        jzaVar.u = false;
                        jzaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                jzaVar.o = false;
                jzaVar.a.c.c();
                iwa iwaVar = jzaVar.r;
                if (iwaVar != null) {
                    iwaVar.run();
                    break;
                }
                break;
            default:
                iwa iwaVar2 = jzaVar.s;
                if (iwaVar2 != null) {
                    iwaVar2.run();
                    break;
                }
                break;
        }
    }
}
