// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pva extends sva {
    public final /* synthetic */ byte f;
    public final /* synthetic */ tva g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pva(tva tvaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = tvaVar;
    }

    @Override // sva
    public final void a() {
        byte b = this.f;
        tva tvaVar = this.g;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                double atan2 = Math.atan2(kvaVar.c - kvaVar.j, kvaVar.b - kvaVar.i) + 3.141592653589793d;
                kva kvaVar2 = tvaVar.h;
                double d = kvaVar2.k / 5.5f;
                float cos = kvaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = tvaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                kva kvaVar3 = tvaVar.h;
                float f = kvaVar3.b + kvaVar3.d;
                float f2 = kvaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                kva kvaVar4 = tvaVar.h;
                float min = Math.min(kvaVar4.d, kvaVar4.e);
                kva kvaVar5 = tvaVar.h;
                float f3 = (0.95105654f * min) + kvaVar5.b;
                float f4 = ((-0.309017f) * min) + kvaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                kva kvaVar6 = tvaVar.h;
                float f5 = kvaVar6.b;
                float abs = kvaVar6.c - Math.abs(kvaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                kva kvaVar7 = tvaVar.h;
                float f6 = kvaVar7.i;
                float f7 = kvaVar7.j;
                kvaVar7.i = f6;
                kvaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                kva kvaVar8 = tvaVar.h;
                this.d = kvaVar8.b;
                this.e = kvaVar8.c;
                break;
        }
    }

    @Override // sva
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        tva tvaVar = this.g;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                double atan2 = Math.atan2(kvaVar.c - kvaVar.j, kvaVar.b - kvaVar.i) + 1.5707963267948966d;
                kva kvaVar2 = tvaVar.h;
                float a = (w0h.a(kvaVar2.b, kvaVar2.c, kvaVar2.i, kvaVar2.j) * 5.5f) / 2.0f;
                kva kvaVar3 = tvaVar.h;
                float f3 = kvaVar3.b;
                float f4 = kvaVar3.c;
                tvaVar.getClass();
                kvaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                kva kvaVar4 = tvaVar.h;
                float a2 = w0h.a(kvaVar4.b, kvaVar4.c, f, f2);
                kvaVar4.e = a2;
                kvaVar4.d = a2;
                return;
            case 2:
                kva kvaVar5 = tvaVar.h;
                float a3 = w0h.a(kvaVar5.b, kvaVar5.c, f, f2);
                kvaVar5.e = a3;
                kvaVar5.d = a3;
                tvaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                tvaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < tvaVar.m.size()) {
                    sva svaVar = (sva) tvaVar.m.get(i);
                    if (svaVar instanceof rva) {
                        svaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                kva kvaVar6 = tvaVar.h;
                kvaVar6.i = f;
                kvaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = kvaVar6.c;
                float f6 = kvaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = kvaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - kvaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + kvaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = kvaVar6.b;
                float f12 = kvaVar6.d;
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
                kvaVar6.i = f;
                kvaVar6.j = f2;
                return;
        }
        while (i < tvaVar.m.size()) {
            sva svaVar2 = (sva) tvaVar.m.get(i);
            if (svaVar2 != this) {
                svaVar2.a();
            }
            i++;
        }
        kva kvaVar7 = tvaVar.h;
        kvaVar7.b = f;
        kvaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ pva(tva tvaVar, byte b) {
        this.f = b;
        this.g = tvaVar;
    }
}
