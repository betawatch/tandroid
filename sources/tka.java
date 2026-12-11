// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tka extends wka {
    public final /* synthetic */ byte f;
    public final /* synthetic */ xka g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tka(xka xkaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = xkaVar;
    }

    @Override // wka
    public final void a() {
        byte b = this.f;
        xka xkaVar = this.g;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                double atan2 = Math.atan2(okaVar.c - okaVar.j, okaVar.b - okaVar.i) + 3.141592653589793d;
                oka okaVar2 = xkaVar.h;
                double d = okaVar2.k / 5.5f;
                float cos = okaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = xkaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                oka okaVar3 = xkaVar.h;
                float f = okaVar3.b + okaVar3.d;
                float f2 = okaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                oka okaVar4 = xkaVar.h;
                float min = Math.min(okaVar4.d, okaVar4.e);
                oka okaVar5 = xkaVar.h;
                float f3 = (0.95105654f * min) + okaVar5.b;
                float f4 = ((-0.309017f) * min) + okaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                oka okaVar6 = xkaVar.h;
                float f5 = okaVar6.b;
                float abs = okaVar6.c - Math.abs(okaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                oka okaVar7 = xkaVar.h;
                float f6 = okaVar7.i;
                float f7 = okaVar7.j;
                okaVar7.i = f6;
                okaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                oka okaVar8 = xkaVar.h;
                this.d = okaVar8.b;
                this.e = okaVar8.c;
                break;
        }
    }

    @Override // wka
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        xka xkaVar = this.g;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                double atan2 = Math.atan2(okaVar.c - okaVar.j, okaVar.b - okaVar.i) + 1.5707963267948966d;
                oka okaVar2 = xkaVar.h;
                float a = (e2f.a(okaVar2.b, okaVar2.c, okaVar2.i, okaVar2.j) * 5.5f) / 2.0f;
                oka okaVar3 = xkaVar.h;
                float f3 = okaVar3.b;
                float f4 = okaVar3.c;
                xkaVar.getClass();
                okaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                oka okaVar4 = xkaVar.h;
                float a2 = e2f.a(okaVar4.b, okaVar4.c, f, f2);
                okaVar4.e = a2;
                okaVar4.d = a2;
                return;
            case 2:
                oka okaVar5 = xkaVar.h;
                float a3 = e2f.a(okaVar5.b, okaVar5.c, f, f2);
                okaVar5.e = a3;
                okaVar5.d = a3;
                xkaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                xkaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < xkaVar.m.size()) {
                    wka wkaVar = (wka) xkaVar.m.get(i);
                    if (wkaVar instanceof vka) {
                        wkaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                oka okaVar6 = xkaVar.h;
                okaVar6.i = f;
                okaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = okaVar6.c;
                float f6 = okaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = okaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - okaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + okaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = okaVar6.b;
                float f12 = okaVar6.d;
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
                okaVar6.i = f;
                okaVar6.j = f2;
                return;
        }
        while (i < xkaVar.m.size()) {
            wka wkaVar2 = (wka) xkaVar.m.get(i);
            if (wkaVar2 != this) {
                wkaVar2.a();
            }
            i++;
        }
        oka okaVar7 = xkaVar.h;
        okaVar7.b = f;
        okaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ tka(xka xkaVar, byte b) {
        this.f = b;
        this.g = xkaVar;
    }
}
