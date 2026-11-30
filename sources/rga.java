// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rga extends uga {
    public final /* synthetic */ byte f;
    public final /* synthetic */ vga g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rga(vga vgaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = vgaVar;
    }

    @Override // uga
    public final void a() {
        byte b = this.f;
        vga vgaVar = this.g;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                double atan2 = Math.atan2(mgaVar.c - mgaVar.j, mgaVar.b - mgaVar.i) + 3.141592653589793d;
                mga mgaVar2 = vgaVar.h;
                double d = mgaVar2.k / 5.5f;
                float cos = mgaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = vgaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                mga mgaVar3 = vgaVar.h;
                float f = mgaVar3.b + mgaVar3.d;
                float f2 = mgaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                mga mgaVar4 = vgaVar.h;
                float min = Math.min(mgaVar4.d, mgaVar4.e);
                mga mgaVar5 = vgaVar.h;
                float f3 = (0.95105654f * min) + mgaVar5.b;
                float f4 = ((-0.309017f) * min) + mgaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                mga mgaVar6 = vgaVar.h;
                float f5 = mgaVar6.b;
                float abs = mgaVar6.c - Math.abs(mgaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                mga mgaVar7 = vgaVar.h;
                float f6 = mgaVar7.i;
                float f7 = mgaVar7.j;
                mgaVar7.i = f6;
                mgaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                mga mgaVar8 = vgaVar.h;
                this.d = mgaVar8.b;
                this.e = mgaVar8.c;
                break;
        }
    }

    @Override // uga
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        vga vgaVar = this.g;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                double atan2 = Math.atan2(mgaVar.c - mgaVar.j, mgaVar.b - mgaVar.i) + 1.5707963267948966d;
                mga mgaVar2 = vgaVar.h;
                float a = (vxe.a(mgaVar2.b, mgaVar2.c, mgaVar2.i, mgaVar2.j) * 5.5f) / 2.0f;
                mga mgaVar3 = vgaVar.h;
                float f3 = mgaVar3.b;
                float f4 = mgaVar3.c;
                vgaVar.getClass();
                mgaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                mga mgaVar4 = vgaVar.h;
                float a2 = vxe.a(mgaVar4.b, mgaVar4.c, f, f2);
                mgaVar4.e = a2;
                mgaVar4.d = a2;
                return;
            case 2:
                mga mgaVar5 = vgaVar.h;
                float a3 = vxe.a(mgaVar5.b, mgaVar5.c, f, f2);
                mgaVar5.e = a3;
                mgaVar5.d = a3;
                vgaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                vgaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < vgaVar.m.size()) {
                    uga ugaVar = (uga) vgaVar.m.get(i);
                    if (ugaVar instanceof tga) {
                        ugaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                mga mgaVar6 = vgaVar.h;
                mgaVar6.i = f;
                mgaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = mgaVar6.c;
                float f6 = mgaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = mgaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - mgaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + mgaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = mgaVar6.b;
                float f12 = mgaVar6.d;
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
                mgaVar6.i = f;
                mgaVar6.j = f2;
                return;
        }
        while (i < vgaVar.m.size()) {
            uga ugaVar2 = (uga) vgaVar.m.get(i);
            if (ugaVar2 != this) {
                ugaVar2.a();
            }
            i++;
        }
        mga mgaVar7 = vgaVar.h;
        mgaVar7.b = f;
        mgaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ rga(vga vgaVar, byte b) {
        this.f = b;
        this.g = vgaVar;
    }
}
