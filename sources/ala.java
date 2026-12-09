// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ala extends dla {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ela g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ala(ela elaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = elaVar;
    }

    @Override // dla
    public final void a() {
        byte b = this.f;
        ela elaVar = this.g;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                double atan2 = Math.atan2(ukaVar.c - ukaVar.j, ukaVar.b - ukaVar.i) + 3.141592653589793d;
                uka ukaVar2 = elaVar.h;
                double d = ukaVar2.k / 5.5f;
                float cos = ukaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = elaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                uka ukaVar3 = elaVar.h;
                float f = ukaVar3.b + ukaVar3.d;
                float f2 = ukaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                uka ukaVar4 = elaVar.h;
                float min = Math.min(ukaVar4.d, ukaVar4.e);
                uka ukaVar5 = elaVar.h;
                float f3 = (0.95105654f * min) + ukaVar5.b;
                float f4 = ((-0.309017f) * min) + ukaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                uka ukaVar6 = elaVar.h;
                float f5 = ukaVar6.b;
                float abs = ukaVar6.c - Math.abs(ukaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                uka ukaVar7 = elaVar.h;
                float f6 = ukaVar7.i;
                float f7 = ukaVar7.j;
                ukaVar7.i = f6;
                ukaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                uka ukaVar8 = elaVar.h;
                this.d = ukaVar8.b;
                this.e = ukaVar8.c;
                break;
        }
    }

    @Override // dla
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        ela elaVar = this.g;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                double atan2 = Math.atan2(ukaVar.c - ukaVar.j, ukaVar.b - ukaVar.i) + 1.5707963267948966d;
                uka ukaVar2 = elaVar.h;
                float a = (n2f.a(ukaVar2.b, ukaVar2.c, ukaVar2.i, ukaVar2.j) * 5.5f) / 2.0f;
                uka ukaVar3 = elaVar.h;
                float f3 = ukaVar3.b;
                float f4 = ukaVar3.c;
                elaVar.getClass();
                ukaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                uka ukaVar4 = elaVar.h;
                float a2 = n2f.a(ukaVar4.b, ukaVar4.c, f, f2);
                ukaVar4.e = a2;
                ukaVar4.d = a2;
                return;
            case 2:
                uka ukaVar5 = elaVar.h;
                float a3 = n2f.a(ukaVar5.b, ukaVar5.c, f, f2);
                ukaVar5.e = a3;
                ukaVar5.d = a3;
                elaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                elaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < elaVar.m.size()) {
                    dla dlaVar = (dla) elaVar.m.get(i);
                    if (dlaVar instanceof cla) {
                        dlaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                uka ukaVar6 = elaVar.h;
                ukaVar6.i = f;
                ukaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = ukaVar6.c;
                float f6 = ukaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = ukaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - ukaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + ukaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = ukaVar6.b;
                float f12 = ukaVar6.d;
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
                ukaVar6.i = f;
                ukaVar6.j = f2;
                return;
        }
        while (i < elaVar.m.size()) {
            dla dlaVar2 = (dla) elaVar.m.get(i);
            if (dlaVar2 != this) {
                dlaVar2.a();
            }
            i++;
        }
        uka ukaVar7 = elaVar.h;
        ukaVar7.b = f;
        ukaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ ala(ela elaVar, byte b) {
        this.f = b;
        this.g = elaVar;
    }
}
