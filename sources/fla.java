// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fla extends ila {
    public final /* synthetic */ byte f;
    public final /* synthetic */ jla g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fla(jla jlaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = jlaVar;
    }

    @Override // ila
    public final void a() {
        byte b = this.f;
        jla jlaVar = this.g;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                double atan2 = Math.atan2(alaVar.c - alaVar.j, alaVar.b - alaVar.i) + 3.141592653589793d;
                ala alaVar2 = jlaVar.h;
                double d = alaVar2.k / 5.5f;
                float cos = alaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = jlaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                ala alaVar3 = jlaVar.h;
                float f = alaVar3.b + alaVar3.d;
                float f2 = alaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                ala alaVar4 = jlaVar.h;
                float min = Math.min(alaVar4.d, alaVar4.e);
                ala alaVar5 = jlaVar.h;
                float f3 = (0.95105654f * min) + alaVar5.b;
                float f4 = ((-0.309017f) * min) + alaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                ala alaVar6 = jlaVar.h;
                float f5 = alaVar6.b;
                float abs = alaVar6.c - Math.abs(alaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                ala alaVar7 = jlaVar.h;
                float f6 = alaVar7.i;
                float f7 = alaVar7.j;
                alaVar7.i = f6;
                alaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                ala alaVar8 = jlaVar.h;
                this.d = alaVar8.b;
                this.e = alaVar8.c;
                break;
        }
    }

    @Override // ila
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        jla jlaVar = this.g;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                double atan2 = Math.atan2(alaVar.c - alaVar.j, alaVar.b - alaVar.i) + 1.5707963267948966d;
                ala alaVar2 = jlaVar.h;
                float a = (srh.a(alaVar2.b, alaVar2.c, alaVar2.i, alaVar2.j) * 5.5f) / 2.0f;
                ala alaVar3 = jlaVar.h;
                float f3 = alaVar3.b;
                float f4 = alaVar3.c;
                jlaVar.getClass();
                alaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                ala alaVar4 = jlaVar.h;
                float a2 = srh.a(alaVar4.b, alaVar4.c, f, f2);
                alaVar4.e = a2;
                alaVar4.d = a2;
                return;
            case 2:
                ala alaVar5 = jlaVar.h;
                float a3 = srh.a(alaVar5.b, alaVar5.c, f, f2);
                alaVar5.e = a3;
                alaVar5.d = a3;
                jlaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                jlaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < jlaVar.m.size()) {
                    ila ilaVar = (ila) jlaVar.m.get(i);
                    if (ilaVar instanceof hla) {
                        ilaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                ala alaVar6 = jlaVar.h;
                alaVar6.i = f;
                alaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = alaVar6.c;
                float f6 = alaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = alaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - alaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + alaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = alaVar6.b;
                float f12 = alaVar6.d;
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
                alaVar6.i = f;
                alaVar6.j = f2;
                return;
        }
        while (i < jlaVar.m.size()) {
            ila ilaVar2 = (ila) jlaVar.m.get(i);
            if (ilaVar2 != this) {
                ilaVar2.a();
            }
            i++;
        }
        ala alaVar7 = jlaVar.h;
        alaVar7.b = f;
        alaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ fla(jla jlaVar, byte b) {
        this.f = b;
        this.g = jlaVar;
    }
}
