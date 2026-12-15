// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dma extends gma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ hma g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dma(hma hmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = hmaVar;
    }

    @Override // gma
    public final void a() {
        byte b = this.f;
        hma hmaVar = this.g;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                double atan2 = Math.atan2(ylaVar.c - ylaVar.j, ylaVar.b - ylaVar.i) + 3.141592653589793d;
                yla ylaVar2 = hmaVar.h;
                double d = ylaVar2.k / 5.5f;
                float cos = ylaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = hmaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                yla ylaVar3 = hmaVar.h;
                float f = ylaVar3.b + ylaVar3.d;
                float f2 = ylaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                yla ylaVar4 = hmaVar.h;
                float min = Math.min(ylaVar4.d, ylaVar4.e);
                yla ylaVar5 = hmaVar.h;
                float f3 = (0.95105654f * min) + ylaVar5.b;
                float f4 = ((-0.309017f) * min) + ylaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                yla ylaVar6 = hmaVar.h;
                float f5 = ylaVar6.b;
                float abs = ylaVar6.c - Math.abs(ylaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                yla ylaVar7 = hmaVar.h;
                float f6 = ylaVar7.i;
                float f7 = ylaVar7.j;
                ylaVar7.i = f6;
                ylaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                yla ylaVar8 = hmaVar.h;
                this.d = ylaVar8.b;
                this.e = ylaVar8.c;
                break;
        }
    }

    @Override // gma
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        hma hmaVar = this.g;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                double atan2 = Math.atan2(ylaVar.c - ylaVar.j, ylaVar.b - ylaVar.i) + 1.5707963267948966d;
                yla ylaVar2 = hmaVar.h;
                float a = (b4f.a(ylaVar2.b, ylaVar2.c, ylaVar2.i, ylaVar2.j) * 5.5f) / 2.0f;
                yla ylaVar3 = hmaVar.h;
                float f3 = ylaVar3.b;
                float f4 = ylaVar3.c;
                hmaVar.getClass();
                ylaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                yla ylaVar4 = hmaVar.h;
                float a2 = b4f.a(ylaVar4.b, ylaVar4.c, f, f2);
                ylaVar4.e = a2;
                ylaVar4.d = a2;
                return;
            case 2:
                yla ylaVar5 = hmaVar.h;
                float a3 = b4f.a(ylaVar5.b, ylaVar5.c, f, f2);
                ylaVar5.e = a3;
                ylaVar5.d = a3;
                hmaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                hmaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < hmaVar.m.size()) {
                    gma gmaVar = (gma) hmaVar.m.get(i);
                    if (gmaVar instanceof fma) {
                        gmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                yla ylaVar6 = hmaVar.h;
                ylaVar6.i = f;
                ylaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = ylaVar6.c;
                float f6 = ylaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = ylaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - ylaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + ylaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = ylaVar6.b;
                float f12 = ylaVar6.d;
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
                ylaVar6.i = f;
                ylaVar6.j = f2;
                return;
        }
        while (i < hmaVar.m.size()) {
            gma gmaVar2 = (gma) hmaVar.m.get(i);
            if (gmaVar2 != this) {
                gmaVar2.a();
            }
            i++;
        }
        yla ylaVar7 = hmaVar.h;
        ylaVar7.b = f;
        ylaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ dma(hma hmaVar, byte b) {
        this.f = b;
        this.g = hmaVar;
    }
}
