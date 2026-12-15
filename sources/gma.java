// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gma extends jma {
    public final /* synthetic */ byte f;
    public final /* synthetic */ kma g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gma(kma kmaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = kmaVar;
    }

    @Override // jma
    public final void a() {
        byte b = this.f;
        kma kmaVar = this.g;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                double atan2 = Math.atan2(bmaVar.c - bmaVar.j, bmaVar.b - bmaVar.i) + 3.141592653589793d;
                bma bmaVar2 = kmaVar.h;
                double d = bmaVar2.k / 5.5f;
                float cos = bmaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = kmaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                bma bmaVar3 = kmaVar.h;
                float f = bmaVar3.b + bmaVar3.d;
                float f2 = bmaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                bma bmaVar4 = kmaVar.h;
                float min = Math.min(bmaVar4.d, bmaVar4.e);
                bma bmaVar5 = kmaVar.h;
                float f3 = (0.95105654f * min) + bmaVar5.b;
                float f4 = ((-0.309017f) * min) + bmaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                bma bmaVar6 = kmaVar.h;
                float f5 = bmaVar6.b;
                float abs = bmaVar6.c - Math.abs(bmaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                bma bmaVar7 = kmaVar.h;
                float f6 = bmaVar7.i;
                float f7 = bmaVar7.j;
                bmaVar7.i = f6;
                bmaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                bma bmaVar8 = kmaVar.h;
                this.d = bmaVar8.b;
                this.e = bmaVar8.c;
                break;
        }
    }

    @Override // jma
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        kma kmaVar = this.g;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                double atan2 = Math.atan2(bmaVar.c - bmaVar.j, bmaVar.b - bmaVar.i) + 1.5707963267948966d;
                bma bmaVar2 = kmaVar.h;
                float a = (l4f.a(bmaVar2.b, bmaVar2.c, bmaVar2.i, bmaVar2.j) * 5.5f) / 2.0f;
                bma bmaVar3 = kmaVar.h;
                float f3 = bmaVar3.b;
                float f4 = bmaVar3.c;
                kmaVar.getClass();
                bmaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                bma bmaVar4 = kmaVar.h;
                float a2 = l4f.a(bmaVar4.b, bmaVar4.c, f, f2);
                bmaVar4.e = a2;
                bmaVar4.d = a2;
                return;
            case 2:
                bma bmaVar5 = kmaVar.h;
                float a3 = l4f.a(bmaVar5.b, bmaVar5.c, f, f2);
                bmaVar5.e = a3;
                bmaVar5.d = a3;
                kmaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                kmaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < kmaVar.m.size()) {
                    jma jmaVar = (jma) kmaVar.m.get(i);
                    if (jmaVar instanceof ima) {
                        jmaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                bma bmaVar6 = kmaVar.h;
                bmaVar6.i = f;
                bmaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = bmaVar6.c;
                float f6 = bmaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = bmaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - bmaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + bmaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = bmaVar6.b;
                float f12 = bmaVar6.d;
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
                bmaVar6.i = f;
                bmaVar6.j = f2;
                return;
        }
        while (i < kmaVar.m.size()) {
            jma jmaVar2 = (jma) kmaVar.m.get(i);
            if (jmaVar2 != this) {
                jmaVar2.a();
            }
            i++;
        }
        bma bmaVar7 = kmaVar.h;
        bmaVar7.b = f;
        bmaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ gma(kma kmaVar, byte b) {
        this.f = b;
        this.g = kmaVar;
    }
}
