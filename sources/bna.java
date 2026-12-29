// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bna extends ena {
    public final /* synthetic */ byte f;
    public final /* synthetic */ fna g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bna(fna fnaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = fnaVar;
    }

    @Override // ena
    public final void a() {
        byte b = this.f;
        fna fnaVar = this.g;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                double atan2 = Math.atan2(vmaVar.c - vmaVar.j, vmaVar.b - vmaVar.i) + 3.141592653589793d;
                vma vmaVar2 = fnaVar.h;
                double d = vmaVar2.k / 5.5f;
                float cos = vmaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = fnaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                vma vmaVar3 = fnaVar.h;
                float f = vmaVar3.b + vmaVar3.d;
                float f2 = vmaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                vma vmaVar4 = fnaVar.h;
                float min = Math.min(vmaVar4.d, vmaVar4.e);
                vma vmaVar5 = fnaVar.h;
                float f3 = (0.95105654f * min) + vmaVar5.b;
                float f4 = ((-0.309017f) * min) + vmaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                vma vmaVar6 = fnaVar.h;
                float f5 = vmaVar6.b;
                float abs = vmaVar6.c - Math.abs(vmaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                vma vmaVar7 = fnaVar.h;
                float f6 = vmaVar7.i;
                float f7 = vmaVar7.j;
                vmaVar7.i = f6;
                vmaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                vma vmaVar8 = fnaVar.h;
                this.d = vmaVar8.b;
                this.e = vmaVar8.c;
                break;
        }
    }

    @Override // ena
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        fna fnaVar = this.g;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                double atan2 = Math.atan2(vmaVar.c - vmaVar.j, vmaVar.b - vmaVar.i) + 1.5707963267948966d;
                vma vmaVar2 = fnaVar.h;
                float a = (lvh.a(vmaVar2.b, vmaVar2.c, vmaVar2.i, vmaVar2.j) * 5.5f) / 2.0f;
                vma vmaVar3 = fnaVar.h;
                float f3 = vmaVar3.b;
                float f4 = vmaVar3.c;
                fnaVar.getClass();
                vmaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                vma vmaVar4 = fnaVar.h;
                float a2 = lvh.a(vmaVar4.b, vmaVar4.c, f, f2);
                vmaVar4.e = a2;
                vmaVar4.d = a2;
                return;
            case 2:
                vma vmaVar5 = fnaVar.h;
                float a3 = lvh.a(vmaVar5.b, vmaVar5.c, f, f2);
                vmaVar5.e = a3;
                vmaVar5.d = a3;
                fnaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                fnaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < fnaVar.m.size()) {
                    ena enaVar = (ena) fnaVar.m.get(i);
                    if (enaVar instanceof dna) {
                        enaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                vma vmaVar6 = fnaVar.h;
                vmaVar6.i = f;
                vmaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = vmaVar6.c;
                float f6 = vmaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = vmaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - vmaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + vmaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = vmaVar6.b;
                float f12 = vmaVar6.d;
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
                vmaVar6.i = f;
                vmaVar6.j = f2;
                return;
        }
        while (i < fnaVar.m.size()) {
            ena enaVar2 = (ena) fnaVar.m.get(i);
            if (enaVar2 != this) {
                enaVar2.a();
            }
            i++;
        }
        vma vmaVar7 = fnaVar.h;
        vmaVar7.b = f;
        vmaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ bna(fna fnaVar, byte b) {
        this.f = b;
        this.g = fnaVar;
    }
}
