// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lia extends oia {
    public final /* synthetic */ byte f;
    public final /* synthetic */ pia g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lia(pia piaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = piaVar;
    }

    @Override // oia
    public final void a() {
        byte b = this.f;
        pia piaVar = this.g;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                double atan2 = Math.atan2(giaVar.c - giaVar.j, giaVar.b - giaVar.i) + 3.141592653589793d;
                gia giaVar2 = piaVar.h;
                double d = giaVar2.k / 5.5f;
                float cos = giaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = piaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                gia giaVar3 = piaVar.h;
                float f = giaVar3.b + giaVar3.d;
                float f2 = giaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                gia giaVar4 = piaVar.h;
                float min = Math.min(giaVar4.d, giaVar4.e);
                gia giaVar5 = piaVar.h;
                float f3 = (0.95105654f * min) + giaVar5.b;
                float f4 = ((-0.309017f) * min) + giaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                gia giaVar6 = piaVar.h;
                float f5 = giaVar6.b;
                float abs = giaVar6.c - Math.abs(giaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                gia giaVar7 = piaVar.h;
                float f6 = giaVar7.i;
                float f7 = giaVar7.j;
                giaVar7.i = f6;
                giaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                gia giaVar8 = piaVar.h;
                this.d = giaVar8.b;
                this.e = giaVar8.c;
                break;
        }
    }

    @Override // oia
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        pia piaVar = this.g;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                double atan2 = Math.atan2(giaVar.c - giaVar.j, giaVar.b - giaVar.i) + 1.5707963267948966d;
                gia giaVar2 = piaVar.h;
                float a = (xze.a(giaVar2.b, giaVar2.c, giaVar2.i, giaVar2.j) * 5.5f) / 2.0f;
                gia giaVar3 = piaVar.h;
                float f3 = giaVar3.b;
                float f4 = giaVar3.c;
                piaVar.getClass();
                giaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                gia giaVar4 = piaVar.h;
                float a2 = xze.a(giaVar4.b, giaVar4.c, f, f2);
                giaVar4.e = a2;
                giaVar4.d = a2;
                return;
            case 2:
                gia giaVar5 = piaVar.h;
                float a3 = xze.a(giaVar5.b, giaVar5.c, f, f2);
                giaVar5.e = a3;
                giaVar5.d = a3;
                piaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                piaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < piaVar.m.size()) {
                    oia oiaVar = (oia) piaVar.m.get(i);
                    if (oiaVar instanceof nia) {
                        oiaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                gia giaVar6 = piaVar.h;
                giaVar6.i = f;
                giaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = giaVar6.c;
                float f6 = giaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = giaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - giaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + giaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = giaVar6.b;
                float f12 = giaVar6.d;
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
                giaVar6.i = f;
                giaVar6.j = f2;
                return;
        }
        while (i < piaVar.m.size()) {
            oia oiaVar2 = (oia) piaVar.m.get(i);
            if (oiaVar2 != this) {
                oiaVar2.a();
            }
            i++;
        }
        gia giaVar7 = piaVar.h;
        giaVar7.b = f;
        giaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ lia(pia piaVar, byte b) {
        this.f = b;
        this.g = piaVar;
    }
}
