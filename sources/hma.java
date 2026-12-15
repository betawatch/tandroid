// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hma extends kma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ lma g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hma(lma lmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = lmaVar;
    }

    @Override // kma
    public final void a() {
        byte b = this.f;
        lma lmaVar = this.g;
        switch (b) {
            case 0:
                cma cmaVar = lmaVar.h;
                double atan2 = Math.atan2(cmaVar.c - cmaVar.j, cmaVar.b - cmaVar.i) + 3.141592653589793d;
                cma cmaVar2 = lmaVar.h;
                double d = cmaVar2.k / 5.5f;
                float cos = cmaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = lmaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                cma cmaVar3 = lmaVar.h;
                float f = cmaVar3.b + cmaVar3.d;
                float f2 = cmaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                cma cmaVar4 = lmaVar.h;
                float min = Math.min(cmaVar4.d, cmaVar4.e);
                cma cmaVar5 = lmaVar.h;
                float f3 = (0.95105654f * min) + cmaVar5.b;
                float f4 = ((-0.309017f) * min) + cmaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                cma cmaVar6 = lmaVar.h;
                float f5 = cmaVar6.b;
                float abs = cmaVar6.c - Math.abs(cmaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                cma cmaVar7 = lmaVar.h;
                float f6 = cmaVar7.i;
                float f7 = cmaVar7.j;
                cmaVar7.i = f6;
                cmaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                cma cmaVar8 = lmaVar.h;
                this.d = cmaVar8.b;
                this.e = cmaVar8.c;
                break;
        }
    }

    @Override // kma
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        lma lmaVar = this.g;
        switch (b) {
            case 0:
                cma cmaVar = lmaVar.h;
                double atan2 = Math.atan2(cmaVar.c - cmaVar.j, cmaVar.b - cmaVar.i) + 1.5707963267948966d;
                cma cmaVar2 = lmaVar.h;
                float a = (n4f.a(cmaVar2.b, cmaVar2.c, cmaVar2.i, cmaVar2.j) * 5.5f) / 2.0f;
                cma cmaVar3 = lmaVar.h;
                float f3 = cmaVar3.b;
                float f4 = cmaVar3.c;
                lmaVar.getClass();
                cmaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                cma cmaVar4 = lmaVar.h;
                float a2 = n4f.a(cmaVar4.b, cmaVar4.c, f, f2);
                cmaVar4.e = a2;
                cmaVar4.d = a2;
                return;
            case 2:
                cma cmaVar5 = lmaVar.h;
                float a3 = n4f.a(cmaVar5.b, cmaVar5.c, f, f2);
                cmaVar5.e = a3;
                cmaVar5.d = a3;
                lmaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                lmaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < lmaVar.m.size()) {
                    kma kmaVar = (kma) lmaVar.m.get(i);
                    if (kmaVar instanceof jma) {
                        kmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                cma cmaVar6 = lmaVar.h;
                cmaVar6.i = f;
                cmaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = cmaVar6.c;
                float f6 = cmaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = cmaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - cmaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + cmaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = cmaVar6.b;
                float f12 = cmaVar6.d;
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
                cmaVar6.i = f;
                cmaVar6.j = f2;
                return;
        }
        while (i < lmaVar.m.size()) {
            kma kmaVar2 = (kma) lmaVar.m.get(i);
            if (kmaVar2 != this) {
                kmaVar2.a();
            }
            i++;
        }
        cma cmaVar7 = lmaVar.h;
        cmaVar7.b = f;
        cmaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ hma(lma lmaVar, byte b) {
        this.f = b;
        this.g = lmaVar;
    }
}
