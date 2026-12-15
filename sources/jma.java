// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jma extends mma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ nma g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jma(nma nmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = nmaVar;
    }

    @Override // mma
    public final void a() {
        byte b = this.f;
        nma nmaVar = this.g;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                double atan2 = Math.atan2(emaVar.c - emaVar.j, emaVar.b - emaVar.i) + 3.141592653589793d;
                ema emaVar2 = nmaVar.h;
                double d = emaVar2.k / 5.5f;
                float cos = emaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = nmaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                ema emaVar3 = nmaVar.h;
                float f = emaVar3.b + emaVar3.d;
                float f2 = emaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                ema emaVar4 = nmaVar.h;
                float min = Math.min(emaVar4.d, emaVar4.e);
                ema emaVar5 = nmaVar.h;
                float f3 = (0.95105654f * min) + emaVar5.b;
                float f4 = ((-0.309017f) * min) + emaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                ema emaVar6 = nmaVar.h;
                float f5 = emaVar6.b;
                float abs = emaVar6.c - Math.abs(emaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                ema emaVar7 = nmaVar.h;
                float f6 = emaVar7.i;
                float f7 = emaVar7.j;
                emaVar7.i = f6;
                emaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                ema emaVar8 = nmaVar.h;
                this.d = emaVar8.b;
                this.e = emaVar8.c;
                break;
        }
    }

    @Override // mma
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        nma nmaVar = this.g;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                double atan2 = Math.atan2(emaVar.c - emaVar.j, emaVar.b - emaVar.i) + 1.5707963267948966d;
                ema emaVar2 = nmaVar.h;
                float a = (p4f.a(emaVar2.b, emaVar2.c, emaVar2.i, emaVar2.j) * 5.5f) / 2.0f;
                ema emaVar3 = nmaVar.h;
                float f3 = emaVar3.b;
                float f4 = emaVar3.c;
                nmaVar.getClass();
                emaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                ema emaVar4 = nmaVar.h;
                float a2 = p4f.a(emaVar4.b, emaVar4.c, f, f2);
                emaVar4.e = a2;
                emaVar4.d = a2;
                return;
            case 2:
                ema emaVar5 = nmaVar.h;
                float a3 = p4f.a(emaVar5.b, emaVar5.c, f, f2);
                emaVar5.e = a3;
                emaVar5.d = a3;
                nmaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                nmaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < nmaVar.m.size()) {
                    mma mmaVar = (mma) nmaVar.m.get(i);
                    if (mmaVar instanceof lma) {
                        mmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                ema emaVar6 = nmaVar.h;
                emaVar6.i = f;
                emaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = emaVar6.c;
                float f6 = emaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = emaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - emaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + emaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = emaVar6.b;
                float f12 = emaVar6.d;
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
                emaVar6.i = f;
                emaVar6.j = f2;
                return;
        }
        while (i < nmaVar.m.size()) {
            mma mmaVar2 = (mma) nmaVar.m.get(i);
            if (mmaVar2 != this) {
                mmaVar2.a();
            }
            i++;
        }
        ema emaVar7 = nmaVar.h;
        emaVar7.b = f;
        emaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ jma(nma nmaVar, byte b) {
        this.f = b;
        this.g = nmaVar;
    }
}
