// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pua extends sua {
    public final /* synthetic */ byte f;
    public final /* synthetic */ tua g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pua(tua tuaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = tuaVar;
    }

    @Override // sua
    public final void a() {
        byte b = this.f;
        tua tuaVar = this.g;
        switch (b) {
            case 0:
                kua kuaVar = tuaVar.h;
                double atan2 = Math.atan2(kuaVar.c - kuaVar.j, kuaVar.b - kuaVar.i) + 3.141592653589793d;
                kua kuaVar2 = tuaVar.h;
                double d = kuaVar2.k / 5.5f;
                float cos = kuaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = tuaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                kua kuaVar3 = tuaVar.h;
                float f = kuaVar3.b + kuaVar3.d;
                float f2 = kuaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                kua kuaVar4 = tuaVar.h;
                float min = Math.min(kuaVar4.d, kuaVar4.e);
                kua kuaVar5 = tuaVar.h;
                float f3 = (0.95105654f * min) + kuaVar5.b;
                float f4 = ((-0.309017f) * min) + kuaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                kua kuaVar6 = tuaVar.h;
                float f5 = kuaVar6.b;
                float abs = kuaVar6.c - Math.abs(kuaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                kua kuaVar7 = tuaVar.h;
                float f6 = kuaVar7.i;
                float f7 = kuaVar7.j;
                kuaVar7.i = f6;
                kuaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                kua kuaVar8 = tuaVar.h;
                this.d = kuaVar8.b;
                this.e = kuaVar8.c;
                break;
        }
    }

    @Override // sua
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        tua tuaVar = this.g;
        switch (b) {
            case 0:
                kua kuaVar = tuaVar.h;
                double atan2 = Math.atan2(kuaVar.c - kuaVar.j, kuaVar.b - kuaVar.i) + 1.5707963267948966d;
                kua kuaVar2 = tuaVar.h;
                float a = (izg.a(kuaVar2.b, kuaVar2.c, kuaVar2.i, kuaVar2.j) * 5.5f) / 2.0f;
                kua kuaVar3 = tuaVar.h;
                float f3 = kuaVar3.b;
                float f4 = kuaVar3.c;
                tuaVar.getClass();
                kuaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                kua kuaVar4 = tuaVar.h;
                float a2 = izg.a(kuaVar4.b, kuaVar4.c, f, f2);
                kuaVar4.e = a2;
                kuaVar4.d = a2;
                return;
            case 2:
                kua kuaVar5 = tuaVar.h;
                float a3 = izg.a(kuaVar5.b, kuaVar5.c, f, f2);
                kuaVar5.e = a3;
                kuaVar5.d = a3;
                tuaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                tuaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < tuaVar.m.size()) {
                    sua suaVar = (sua) tuaVar.m.get(i);
                    if (suaVar instanceof rua) {
                        suaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                kua kuaVar6 = tuaVar.h;
                kuaVar6.i = f;
                kuaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = kuaVar6.c;
                float f6 = kuaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = kuaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - kuaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + kuaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = kuaVar6.b;
                float f12 = kuaVar6.d;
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
                kuaVar6.i = f;
                kuaVar6.j = f2;
                return;
        }
        while (i < tuaVar.m.size()) {
            sua suaVar2 = (sua) tuaVar.m.get(i);
            if (suaVar2 != this) {
                suaVar2.a();
            }
            i++;
        }
        kua kuaVar7 = tuaVar.h;
        kuaVar7.b = f;
        kuaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ pua(tua tuaVar, byte b) {
        this.f = b;
        this.g = tuaVar;
    }
}
