// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hoa extends koa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ loa g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hoa(loa loaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = loaVar;
    }

    @Override // koa
    public final void a() {
        byte b = this.f;
        loa loaVar = this.g;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                double atan2 = Math.atan2(coaVar.c - coaVar.j, coaVar.b - coaVar.i) + 3.141592653589793d;
                coa coaVar2 = loaVar.h;
                double d = coaVar2.k / 5.5f;
                float cos = coaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = loaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                coa coaVar3 = loaVar.h;
                float f = coaVar3.b + coaVar3.d;
                float f2 = coaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                coa coaVar4 = loaVar.h;
                float min = Math.min(coaVar4.d, coaVar4.e);
                coa coaVar5 = loaVar.h;
                float f3 = (0.95105654f * min) + coaVar5.b;
                float f4 = ((-0.309017f) * min) + coaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                coa coaVar6 = loaVar.h;
                float f5 = coaVar6.b;
                float abs = coaVar6.c - Math.abs(coaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                coa coaVar7 = loaVar.h;
                float f6 = coaVar7.i;
                float f7 = coaVar7.j;
                coaVar7.i = f6;
                coaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                coa coaVar8 = loaVar.h;
                this.d = coaVar8.b;
                this.e = coaVar8.c;
                break;
        }
    }

    @Override // koa
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        loa loaVar = this.g;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                double atan2 = Math.atan2(coaVar.c - coaVar.j, coaVar.b - coaVar.i) + 1.5707963267948966d;
                coa coaVar2 = loaVar.h;
                float a = (s7f.a(coaVar2.b, coaVar2.c, coaVar2.i, coaVar2.j) * 5.5f) / 2.0f;
                coa coaVar3 = loaVar.h;
                float f3 = coaVar3.b;
                float f4 = coaVar3.c;
                loaVar.getClass();
                coaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                coa coaVar4 = loaVar.h;
                float a2 = s7f.a(coaVar4.b, coaVar4.c, f, f2);
                coaVar4.e = a2;
                coaVar4.d = a2;
                return;
            case 2:
                coa coaVar5 = loaVar.h;
                float a3 = s7f.a(coaVar5.b, coaVar5.c, f, f2);
                coaVar5.e = a3;
                coaVar5.d = a3;
                loaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                loaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < loaVar.m.size()) {
                    koa koaVar = (koa) loaVar.m.get(i);
                    if (koaVar instanceof joa) {
                        koaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                coa coaVar6 = loaVar.h;
                coaVar6.i = f;
                coaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = coaVar6.c;
                float f6 = coaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = coaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - coaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + coaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = coaVar6.b;
                float f12 = coaVar6.d;
                if (f > f11 - f12 && f < f11 + f12) {
                    if (f2 <= f5 && f2 > f7) {
                        this.e = f7;
                        f2 = f7;
                    } else if (f2 > f5) {
                        float f13 = f5 + f6;
                        if (f2 < f13) {
                            this.e = f13;
                            f2 = f13;
                        }
                    }
                }
                coaVar6.i = f;
                coaVar6.j = f2;
                return;
        }
        while (i < loaVar.m.size()) {
            koa koaVar2 = (koa) loaVar.m.get(i);
            if (koaVar2 != this) {
                koaVar2.a();
            }
            i++;
        }
        coa coaVar7 = loaVar.h;
        coaVar7.b = f;
        coaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ hoa(loa loaVar, byte b) {
        this.f = b;
        this.g = loaVar;
    }
}
