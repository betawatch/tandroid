// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mia extends pia {
    public final /* synthetic */ byte f;
    public final /* synthetic */ qia g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mia(qia qiaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = qiaVar;
    }

    @Override // pia
    public final void a() {
        byte b = this.f;
        qia qiaVar = this.g;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                double atan2 = Math.atan2(hiaVar.c - hiaVar.j, hiaVar.b - hiaVar.i) + 3.141592653589793d;
                hia hiaVar2 = qiaVar.h;
                double d = hiaVar2.k / 5.5f;
                float cos = hiaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = qiaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                hia hiaVar3 = qiaVar.h;
                float f = hiaVar3.b + hiaVar3.d;
                float f2 = hiaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                hia hiaVar4 = qiaVar.h;
                float min = Math.min(hiaVar4.d, hiaVar4.e);
                hia hiaVar5 = qiaVar.h;
                float f3 = (0.95105654f * min) + hiaVar5.b;
                float f4 = ((-0.309017f) * min) + hiaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                hia hiaVar6 = qiaVar.h;
                float f5 = hiaVar6.b;
                float abs = hiaVar6.c - Math.abs(hiaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                hia hiaVar7 = qiaVar.h;
                float f6 = hiaVar7.i;
                float f7 = hiaVar7.j;
                hiaVar7.i = f6;
                hiaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                hia hiaVar8 = qiaVar.h;
                this.d = hiaVar8.b;
                this.e = hiaVar8.c;
                break;
        }
    }

    @Override // pia
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        qia qiaVar = this.g;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                double atan2 = Math.atan2(hiaVar.c - hiaVar.j, hiaVar.b - hiaVar.i) + 1.5707963267948966d;
                hia hiaVar2 = qiaVar.h;
                float a = (yze.a(hiaVar2.b, hiaVar2.c, hiaVar2.i, hiaVar2.j) * 5.5f) / 2.0f;
                hia hiaVar3 = qiaVar.h;
                float f3 = hiaVar3.b;
                float f4 = hiaVar3.c;
                qiaVar.getClass();
                hiaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                hia hiaVar4 = qiaVar.h;
                float a2 = yze.a(hiaVar4.b, hiaVar4.c, f, f2);
                hiaVar4.e = a2;
                hiaVar4.d = a2;
                return;
            case 2:
                hia hiaVar5 = qiaVar.h;
                float a3 = yze.a(hiaVar5.b, hiaVar5.c, f, f2);
                hiaVar5.e = a3;
                hiaVar5.d = a3;
                qiaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                qiaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < qiaVar.m.size()) {
                    pia piaVar = (pia) qiaVar.m.get(i);
                    if (piaVar instanceof oia) {
                        piaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                hia hiaVar6 = qiaVar.h;
                hiaVar6.i = f;
                hiaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = hiaVar6.c;
                float f6 = hiaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = hiaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - hiaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + hiaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = hiaVar6.b;
                float f12 = hiaVar6.d;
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
                hiaVar6.i = f;
                hiaVar6.j = f2;
                return;
        }
        while (i < qiaVar.m.size()) {
            pia piaVar2 = (pia) qiaVar.m.get(i);
            if (piaVar2 != this) {
                piaVar2.a();
            }
            i++;
        }
        hia hiaVar7 = qiaVar.h;
        hiaVar7.b = f;
        hiaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ mia(qia qiaVar, byte b) {
        this.f = b;
        this.g = qiaVar;
    }
}
