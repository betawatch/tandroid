// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class isa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ osa b;

    public /* synthetic */ isa(osa osaVar, byte b) {
        this.a = b;
        this.b = osaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        osa osaVar = this.b;
        switch (b) {
            case 0:
                osaVar.b();
                break;
            case 1:
                xsa xsaVar = osaVar.a;
                if (!osaVar.u) {
                    osaVar.v = false;
                    if (osaVar.o) {
                        osaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - osaVar.m) / 1000.0f, 0.25f);
                        float f = osaVar.n + min;
                        osaVar.n = f;
                        float f2 = osaVar.j.f(f > pm.V1(0.1f, 1.0f, osaVar.t), min);
                        float f3 = osaVar.k.f(osaVar.n > pm.V1(0.1f, 1.0f, osaVar.t), min);
                        float f4 = osaVar.i.f(osaVar.j.b(0.5f), min);
                        float f5 = osaVar.h.f(osaVar.j.b(0.5f) && osaVar.i.b(0.5f), min);
                        osaVar.m = currentTimeMillis;
                        if (osaVar.j.c() && osaVar.i.c() && osaVar.h.c() && !osaVar.p) {
                            osaVar.p = true;
                            pm.h3(new isa(osaVar, (byte) 2));
                        }
                        if (osaVar.j.c() && osaVar.i.c() && osaVar.h.b(0.25f) && !osaVar.q) {
                            osaVar.q = true;
                            pm.h3(new isa(osaVar, (byte) 3));
                        }
                        tsa tsaVar = osaVar.b;
                        if (tsaVar != null) {
                            ksa ksaVar = osaVar.h;
                            jsa jsaVar = ksaVar.b;
                            float f6 = ksaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            jsa jsaVar2 = ksaVar.i;
                            boolean z = jsaVar == jsaVar2;
                            jsa jsaVar3 = ksaVar.c;
                            boolean z2 = jsaVar3 == jsaVar2;
                            jsa jsaVar4 = ksaVar.d;
                            tsaVar.a(jsaVar, f7, z, jsaVar3, f6, z2, jsaVar4, f6 + 1.0f, jsaVar4 == jsaVar2);
                        }
                        tsa tsaVar2 = osaVar.c;
                        if (tsaVar2 != null) {
                            ksa ksaVar2 = osaVar.i;
                            jsa jsaVar5 = ksaVar2.b;
                            float f8 = ksaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            jsa jsaVar6 = ksaVar2.i;
                            boolean z3 = jsaVar5 == jsaVar6;
                            jsa jsaVar7 = ksaVar2.c;
                            boolean z4 = jsaVar7 == jsaVar6;
                            jsa jsaVar8 = ksaVar2.d;
                            tsaVar2.a(jsaVar5, f9, z3, jsaVar7, f8, z4, jsaVar8, f8 + 1.0f, jsaVar8 == jsaVar6);
                        }
                        tsa tsaVar3 = osaVar.d;
                        if (tsaVar3 != null) {
                            ksa ksaVar3 = osaVar.k;
                            jsa jsaVar9 = ksaVar3.b;
                            float f10 = ksaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            jsa jsaVar10 = ksaVar3.i;
                            boolean z5 = jsaVar9 == jsaVar10;
                            jsa jsaVar11 = ksaVar3.c;
                            boolean z6 = jsaVar11 == jsaVar10;
                            jsa jsaVar12 = ksaVar3.d;
                            tsaVar3.a(jsaVar9, f11, z5, jsaVar11, f10, z6, jsaVar12, f10 + 1.0f, jsaVar12 == jsaVar10);
                        }
                        xsaVar.g(0, ((nsa) osaVar.i.c).c, true);
                        rsa rsaVar = xsaVar.c;
                        ksa ksaVar4 = osaVar.h;
                        jsa jsaVar13 = ksaVar4.b;
                        msa msaVar = (msa) jsaVar13;
                        float f12 = ksaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        jsa jsaVar14 = ksaVar4.i;
                        boolean z7 = jsaVar13 == jsaVar14;
                        jsa jsaVar15 = ksaVar4.c;
                        msa msaVar2 = (msa) jsaVar15;
                        boolean z8 = jsaVar15 == jsaVar14;
                        jsa jsaVar16 = ksaVar4.d;
                        msa msaVar3 = (msa) jsaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = jsaVar16 == jsaVar14;
                        ksa ksaVar5 = osaVar.j;
                        lsa lsaVar = (lsa) ksaVar5.b;
                        float f15 = ksaVar5.e - f2;
                        lsa lsaVar2 = (lsa) ksaVar5.c;
                        lsa lsaVar3 = (lsa) ksaVar5.d;
                        rsaVar.a = msaVar;
                        rsaVar.b = msaVar2;
                        rsaVar.c = msaVar3;
                        rsaVar.d = f13;
                        rsaVar.e = f12;
                        rsaVar.f = f14;
                        rsaVar.h = z7;
                        rsaVar.n = z8;
                        rsaVar.r = z9;
                        rsaVar.s = lsaVar;
                        rsaVar.w = lsaVar2;
                        rsaVar.x = lsaVar3;
                        rsaVar.y = f15 - 1.0f;
                        rsaVar.H = f15;
                        rsaVar.I = f15 + 1.0f;
                        rsaVar.invalidate();
                        osaVar.u = false;
                        osaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                osaVar.o = false;
                osaVar.a.c.c();
                fra fraVar = osaVar.r;
                if (fraVar != null) {
                    fraVar.run();
                    break;
                }
                break;
            default:
                fra fraVar2 = osaVar.s;
                if (fraVar2 != null) {
                    fraVar2.run();
                    break;
                }
                break;
        }
    }
}
