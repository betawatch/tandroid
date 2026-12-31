// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qga extends tga {
    public final /* synthetic */ byte f;
    public final /* synthetic */ uga g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qga(uga ugaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = ugaVar;
    }

    @Override // tga
    public final void a() {
        byte b = this.f;
        uga ugaVar = this.g;
        switch (b) {
            case 0:
                kga kgaVar = ugaVar.h;
                double atan2 = Math.atan2(kgaVar.c - kgaVar.j, kgaVar.b - kgaVar.i) + 3.141592653589793d;
                kga kgaVar2 = ugaVar.h;
                double d = kgaVar2.k / 5.5f;
                float cos = kgaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = ugaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                kga kgaVar3 = ugaVar.h;
                float f = kgaVar3.b + kgaVar3.d;
                float f2 = kgaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                kga kgaVar4 = ugaVar.h;
                float min = Math.min(kgaVar4.d, kgaVar4.e);
                kga kgaVar5 = ugaVar.h;
                float f3 = (0.95105654f * min) + kgaVar5.b;
                float f4 = ((-0.309017f) * min) + kgaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                kga kgaVar6 = ugaVar.h;
                float f5 = kgaVar6.b;
                float abs = kgaVar6.c - Math.abs(kgaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                kga kgaVar7 = ugaVar.h;
                float f6 = kgaVar7.i;
                float f7 = kgaVar7.j;
                kgaVar7.i = f6;
                kgaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                kga kgaVar8 = ugaVar.h;
                this.d = kgaVar8.b;
                this.e = kgaVar8.c;
                break;
        }
    }

    @Override // tga
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        uga ugaVar = this.g;
        switch (b) {
            case 0:
                kga kgaVar = ugaVar.h;
                double atan2 = Math.atan2(kgaVar.c - kgaVar.j, kgaVar.b - kgaVar.i) + 1.5707963267948966d;
                kga kgaVar2 = ugaVar.h;
                float a = (n3i.a(kgaVar2.b, kgaVar2.c, kgaVar2.i, kgaVar2.j) * 5.5f) / 2.0f;
                kga kgaVar3 = ugaVar.h;
                float f3 = kgaVar3.b;
                float f4 = kgaVar3.c;
                ugaVar.getClass();
                kgaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                kga kgaVar4 = ugaVar.h;
                float a2 = n3i.a(kgaVar4.b, kgaVar4.c, f, f2);
                kgaVar4.e = a2;
                kgaVar4.d = a2;
                return;
            case 2:
                kga kgaVar5 = ugaVar.h;
                float a3 = n3i.a(kgaVar5.b, kgaVar5.c, f, f2);
                kgaVar5.e = a3;
                kgaVar5.d = a3;
                ugaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                ugaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < ugaVar.m.size()) {
                    tga tgaVar = (tga) ugaVar.m.get(i);
                    if (tgaVar instanceof sga) {
                        tgaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                kga kgaVar6 = ugaVar.h;
                kgaVar6.i = f;
                kgaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = kgaVar6.c;
                float f6 = kgaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = kgaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - kgaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + kgaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = kgaVar6.b;
                float f12 = kgaVar6.d;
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
                kgaVar6.i = f;
                kgaVar6.j = f2;
                return;
        }
        while (i < ugaVar.m.size()) {
            tga tgaVar2 = (tga) ugaVar.m.get(i);
            if (tgaVar2 != this) {
                tgaVar2.a();
            }
            i++;
        }
        kga kgaVar7 = ugaVar.h;
        kgaVar7.b = f;
        kgaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ qga(uga ugaVar, byte b) {
        this.f = b;
        this.g = ugaVar;
    }
}
