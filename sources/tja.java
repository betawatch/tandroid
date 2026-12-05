// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tja extends wja {
    public final /* synthetic */ byte f;
    public final /* synthetic */ xja g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tja(xja xjaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = xjaVar;
    }

    @Override // wja
    public final void a() {
        byte b = this.f;
        xja xjaVar = this.g;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                double atan2 = Math.atan2(ojaVar.c - ojaVar.j, ojaVar.b - ojaVar.i) + 3.141592653589793d;
                oja ojaVar2 = xjaVar.h;
                double d = ojaVar2.k / 5.5f;
                float cos = ojaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = xjaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                oja ojaVar3 = xjaVar.h;
                float f = ojaVar3.b + ojaVar3.d;
                float f2 = ojaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                oja ojaVar4 = xjaVar.h;
                float min = Math.min(ojaVar4.d, ojaVar4.e);
                oja ojaVar5 = xjaVar.h;
                float f3 = (0.95105654f * min) + ojaVar5.b;
                float f4 = ((-0.309017f) * min) + ojaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                oja ojaVar6 = xjaVar.h;
                float f5 = ojaVar6.b;
                float abs = ojaVar6.c - Math.abs(ojaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                oja ojaVar7 = xjaVar.h;
                float f6 = ojaVar7.i;
                float f7 = ojaVar7.j;
                ojaVar7.i = f6;
                ojaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                oja ojaVar8 = xjaVar.h;
                this.d = ojaVar8.b;
                this.e = ojaVar8.c;
                break;
        }
    }

    @Override // wja
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        xja xjaVar = this.g;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                double atan2 = Math.atan2(ojaVar.c - ojaVar.j, ojaVar.b - ojaVar.i) + 1.5707963267948966d;
                oja ojaVar2 = xjaVar.h;
                float a = (o1f.a(ojaVar2.b, ojaVar2.c, ojaVar2.i, ojaVar2.j) * 5.5f) / 2.0f;
                oja ojaVar3 = xjaVar.h;
                float f3 = ojaVar3.b;
                float f4 = ojaVar3.c;
                xjaVar.getClass();
                ojaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                oja ojaVar4 = xjaVar.h;
                float a2 = o1f.a(ojaVar4.b, ojaVar4.c, f, f2);
                ojaVar4.e = a2;
                ojaVar4.d = a2;
                return;
            case 2:
                oja ojaVar5 = xjaVar.h;
                float a3 = o1f.a(ojaVar5.b, ojaVar5.c, f, f2);
                ojaVar5.e = a3;
                ojaVar5.d = a3;
                xjaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                xjaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < xjaVar.m.size()) {
                    wja wjaVar = (wja) xjaVar.m.get(i);
                    if (wjaVar instanceof vja) {
                        wjaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                oja ojaVar6 = xjaVar.h;
                ojaVar6.i = f;
                ojaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = ojaVar6.c;
                float f6 = ojaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = ojaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - ojaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + ojaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = ojaVar6.b;
                float f12 = ojaVar6.d;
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
                ojaVar6.i = f;
                ojaVar6.j = f2;
                return;
        }
        while (i < xjaVar.m.size()) {
            wja wjaVar2 = (wja) xjaVar.m.get(i);
            if (wjaVar2 != this) {
                wjaVar2.a();
            }
            i++;
        }
        oja ojaVar7 = xjaVar.h;
        ojaVar7.b = f;
        ojaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ tja(xja xjaVar, byte b) {
        this.f = b;
        this.g = xjaVar;
    }
}
