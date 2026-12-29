// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class b4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4b b;

    public /* synthetic */ b4b(h4b h4bVar, byte b) {
        this.a = b;
        this.b = h4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h4b h4bVar = this.b;
        switch (b) {
            case 0:
                h4bVar.b();
                break;
            case 1:
                r4b r4bVar = h4bVar.a;
                if (!h4bVar.u) {
                    h4bVar.v = false;
                    if (h4bVar.o) {
                        h4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - h4bVar.m) / 1000.0f, 0.25f);
                        float f = h4bVar.n + min;
                        h4bVar.n = f;
                        float f2 = h4bVar.j.f(f > nm.V1(0.1f, 1.0f, h4bVar.t), min);
                        float f3 = h4bVar.k.f(h4bVar.n > nm.V1(0.1f, 1.0f, h4bVar.t), min);
                        float f4 = h4bVar.i.f(h4bVar.j.b(0.5f), min);
                        float f5 = h4bVar.h.f(h4bVar.j.b(0.5f) && h4bVar.i.b(0.5f), min);
                        h4bVar.m = currentTimeMillis;
                        if (h4bVar.j.c() && h4bVar.i.c() && h4bVar.h.c() && !h4bVar.p) {
                            h4bVar.p = true;
                            nm.h3(new b4b(h4bVar, (byte) 2));
                        }
                        if (h4bVar.j.c() && h4bVar.i.c() && h4bVar.h.b(0.25f) && !h4bVar.q) {
                            h4bVar.q = true;
                            nm.h3(new b4b(h4bVar, (byte) 3));
                        }
                        m4b m4bVar = h4bVar.b;
                        if (m4bVar != null) {
                            d4b d4bVar = h4bVar.h;
                            c4b c4bVar = d4bVar.b;
                            float f6 = d4bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            c4b c4bVar2 = d4bVar.i;
                            boolean z = c4bVar == c4bVar2;
                            c4b c4bVar3 = d4bVar.c;
                            boolean z2 = c4bVar3 == c4bVar2;
                            c4b c4bVar4 = d4bVar.d;
                            m4bVar.a(c4bVar, f7, z, c4bVar3, f6, z2, c4bVar4, f6 + 1.0f, c4bVar4 == c4bVar2);
                        }
                        m4b m4bVar2 = h4bVar.c;
                        if (m4bVar2 != null) {
                            d4b d4bVar2 = h4bVar.i;
                            c4b c4bVar5 = d4bVar2.b;
                            float f8 = d4bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            c4b c4bVar6 = d4bVar2.i;
                            boolean z3 = c4bVar5 == c4bVar6;
                            c4b c4bVar7 = d4bVar2.c;
                            boolean z4 = c4bVar7 == c4bVar6;
                            c4b c4bVar8 = d4bVar2.d;
                            m4bVar2.a(c4bVar5, f9, z3, c4bVar7, f8, z4, c4bVar8, f8 + 1.0f, c4bVar8 == c4bVar6);
                        }
                        m4b m4bVar3 = h4bVar.d;
                        if (m4bVar3 != null) {
                            d4b d4bVar3 = h4bVar.k;
                            c4b c4bVar9 = d4bVar3.b;
                            float f10 = d4bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            c4b c4bVar10 = d4bVar3.i;
                            boolean z5 = c4bVar9 == c4bVar10;
                            c4b c4bVar11 = d4bVar3.c;
                            boolean z6 = c4bVar11 == c4bVar10;
                            c4b c4bVar12 = d4bVar3.d;
                            m4bVar3.a(c4bVar9, f11, z5, c4bVar11, f10, z6, c4bVar12, f10 + 1.0f, c4bVar12 == c4bVar10);
                        }
                        r4bVar.g(0, ((g4b) h4bVar.i.c).c, true);
                        k4b k4bVar = r4bVar.c;
                        d4b d4bVar4 = h4bVar.h;
                        c4b c4bVar13 = d4bVar4.b;
                        f4b f4bVar = (f4b) c4bVar13;
                        float f12 = d4bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        c4b c4bVar14 = d4bVar4.i;
                        boolean z7 = c4bVar13 == c4bVar14;
                        c4b c4bVar15 = d4bVar4.c;
                        f4b f4bVar2 = (f4b) c4bVar15;
                        boolean z8 = c4bVar15 == c4bVar14;
                        c4b c4bVar16 = d4bVar4.d;
                        f4b f4bVar3 = (f4b) c4bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = c4bVar16 == c4bVar14;
                        d4b d4bVar5 = h4bVar.j;
                        e4b e4bVar = (e4b) d4bVar5.b;
                        float f15 = d4bVar5.e - f2;
                        e4b e4bVar2 = (e4b) d4bVar5.c;
                        e4b e4bVar3 = (e4b) d4bVar5.d;
                        k4bVar.a = f4bVar;
                        k4bVar.b = f4bVar2;
                        k4bVar.c = f4bVar3;
                        k4bVar.d = f13;
                        k4bVar.e = f12;
                        k4bVar.f = f14;
                        k4bVar.h = z7;
                        k4bVar.n = z8;
                        k4bVar.r = z9;
                        k4bVar.s = e4bVar;
                        k4bVar.w = e4bVar2;
                        k4bVar.x = e4bVar3;
                        k4bVar.y = f15 - 1.0f;
                        k4bVar.H = f15;
                        k4bVar.I = f15 + 1.0f;
                        k4bVar.invalidate();
                        h4bVar.u = false;
                        h4bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                h4bVar.o = false;
                h4bVar.a.c.c();
                f1b f1bVar = h4bVar.r;
                if (f1bVar != null) {
                    f1bVar.run();
                    break;
                }
                break;
            default:
                f1b f1bVar2 = h4bVar.s;
                if (f1bVar2 != null) {
                    f1bVar2.run();
                    break;
                }
                break;
        }
    }
}
