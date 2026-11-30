// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lfa extends ofa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ pfa g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfa(pfa pfaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = pfaVar;
    }

    @Override // ofa
    public final void a() {
        byte b = this.f;
        pfa pfaVar = this.g;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                double atan2 = Math.atan2(gfaVar.c - gfaVar.j, gfaVar.b - gfaVar.i) + 3.141592653589793d;
                gfa gfaVar2 = pfaVar.h;
                double d = gfaVar2.k / 5.5f;
                float cos = gfaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = pfaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                gfa gfaVar3 = pfaVar.h;
                float f = gfaVar3.b + gfaVar3.d;
                float f2 = gfaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                gfa gfaVar4 = pfaVar.h;
                float min = Math.min(gfaVar4.d, gfaVar4.e);
                gfa gfaVar5 = pfaVar.h;
                float f3 = (0.95105654f * min) + gfaVar5.b;
                float f4 = ((-0.309017f) * min) + gfaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                gfa gfaVar6 = pfaVar.h;
                float f5 = gfaVar6.b;
                float abs = gfaVar6.c - Math.abs(gfaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                gfa gfaVar7 = pfaVar.h;
                float f6 = gfaVar7.i;
                float f7 = gfaVar7.j;
                gfaVar7.i = f6;
                gfaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                gfa gfaVar8 = pfaVar.h;
                this.d = gfaVar8.b;
                this.e = gfaVar8.c;
                break;
        }
    }

    @Override // ofa
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        pfa pfaVar = this.g;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                double atan2 = Math.atan2(gfaVar.c - gfaVar.j, gfaVar.b - gfaVar.i) + 1.5707963267948966d;
                gfa gfaVar2 = pfaVar.h;
                float a = (awe.a(gfaVar2.b, gfaVar2.c, gfaVar2.i, gfaVar2.j) * 5.5f) / 2.0f;
                gfa gfaVar3 = pfaVar.h;
                float f3 = gfaVar3.b;
                float f4 = gfaVar3.c;
                pfaVar.getClass();
                gfaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                gfa gfaVar4 = pfaVar.h;
                float a2 = awe.a(gfaVar4.b, gfaVar4.c, f, f2);
                gfaVar4.e = a2;
                gfaVar4.d = a2;
                return;
            case 2:
                gfa gfaVar5 = pfaVar.h;
                float a3 = awe.a(gfaVar5.b, gfaVar5.c, f, f2);
                gfaVar5.e = a3;
                gfaVar5.d = a3;
                pfaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                pfaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < pfaVar.m.size()) {
                    ofa ofaVar = (ofa) pfaVar.m.get(i);
                    if (ofaVar instanceof nfa) {
                        ofaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                gfa gfaVar6 = pfaVar.h;
                gfaVar6.i = f;
                gfaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = gfaVar6.c;
                float f6 = gfaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = gfaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - gfaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + gfaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = gfaVar6.b;
                float f12 = gfaVar6.d;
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
                gfaVar6.i = f;
                gfaVar6.j = f2;
                return;
        }
        while (i < pfaVar.m.size()) {
            ofa ofaVar2 = (ofa) pfaVar.m.get(i);
            if (ofaVar2 != this) {
                ofaVar2.a();
            }
            i++;
        }
        gfa gfaVar7 = pfaVar.h;
        gfaVar7.b = f;
        gfaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ lfa(pfa pfaVar, byte b) {
        this.f = b;
        this.g = pfaVar;
    }
}
