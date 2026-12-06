// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eka extends hka {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ika g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eka(ika ikaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = ikaVar;
    }

    @Override // hka
    public final void a() {
        byte b = this.f;
        ika ikaVar = this.g;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                double atan2 = Math.atan2(zjaVar.c - zjaVar.j, zjaVar.b - zjaVar.i) + 3.141592653589793d;
                zja zjaVar2 = ikaVar.h;
                double d = zjaVar2.k / 5.5f;
                float cos = zjaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = ikaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                zja zjaVar3 = ikaVar.h;
                float f = zjaVar3.b + zjaVar3.d;
                float f2 = zjaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                zja zjaVar4 = ikaVar.h;
                float min = Math.min(zjaVar4.d, zjaVar4.e);
                zja zjaVar5 = ikaVar.h;
                float f3 = (0.95105654f * min) + zjaVar5.b;
                float f4 = ((-0.309017f) * min) + zjaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                zja zjaVar6 = ikaVar.h;
                float f5 = zjaVar6.b;
                float abs = zjaVar6.c - Math.abs(zjaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                zja zjaVar7 = ikaVar.h;
                float f6 = zjaVar7.i;
                float f7 = zjaVar7.j;
                zjaVar7.i = f6;
                zjaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                zja zjaVar8 = ikaVar.h;
                this.d = zjaVar8.b;
                this.e = zjaVar8.c;
                break;
        }
    }

    @Override // hka
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        ika ikaVar = this.g;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                double atan2 = Math.atan2(zjaVar.c - zjaVar.j, zjaVar.b - zjaVar.i) + 1.5707963267948966d;
                zja zjaVar2 = ikaVar.h;
                float a = (s1f.a(zjaVar2.b, zjaVar2.c, zjaVar2.i, zjaVar2.j) * 5.5f) / 2.0f;
                zja zjaVar3 = ikaVar.h;
                float f3 = zjaVar3.b;
                float f4 = zjaVar3.c;
                ikaVar.getClass();
                zjaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                zja zjaVar4 = ikaVar.h;
                float a2 = s1f.a(zjaVar4.b, zjaVar4.c, f, f2);
                zjaVar4.e = a2;
                zjaVar4.d = a2;
                return;
            case 2:
                zja zjaVar5 = ikaVar.h;
                float a3 = s1f.a(zjaVar5.b, zjaVar5.c, f, f2);
                zjaVar5.e = a3;
                zjaVar5.d = a3;
                ikaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                ikaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < ikaVar.m.size()) {
                    hka hkaVar = (hka) ikaVar.m.get(i);
                    if (hkaVar instanceof gka) {
                        hkaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                zja zjaVar6 = ikaVar.h;
                zjaVar6.i = f;
                zjaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = zjaVar6.c;
                float f6 = zjaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = zjaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - zjaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + zjaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = zjaVar6.b;
                float f12 = zjaVar6.d;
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
                zjaVar6.i = f;
                zjaVar6.j = f2;
                return;
        }
        while (i < ikaVar.m.size()) {
            hka hkaVar2 = (hka) ikaVar.m.get(i);
            if (hkaVar2 != this) {
                hkaVar2.a();
            }
            i++;
        }
        zja zjaVar7 = ikaVar.h;
        zjaVar7.b = f;
        zjaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ eka(ika ikaVar, byte b) {
        this.f = b;
        this.g = ikaVar;
    }
}
