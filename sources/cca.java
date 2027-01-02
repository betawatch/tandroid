// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cca extends fca {
    public final /* synthetic */ byte f;
    public final /* synthetic */ gca g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cca(gca gcaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = gcaVar;
    }

    @Override // fca
    public final void a() {
        byte b = this.f;
        gca gcaVar = this.g;
        switch (b) {
            case 0:
                wba wbaVar = gcaVar.h;
                double atan2 = Math.atan2(wbaVar.c - wbaVar.j, wbaVar.b - wbaVar.i) + 3.141592653589793d;
                wba wbaVar2 = gcaVar.h;
                double d = wbaVar2.k / 5.5f;
                float cos = wbaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = gcaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                wba wbaVar3 = gcaVar.h;
                float f = wbaVar3.b + wbaVar3.d;
                float f2 = wbaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                wba wbaVar4 = gcaVar.h;
                float min = Math.min(wbaVar4.d, wbaVar4.e);
                wba wbaVar5 = gcaVar.h;
                float f3 = (0.95105654f * min) + wbaVar5.b;
                float f4 = ((-0.309017f) * min) + wbaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                wba wbaVar6 = gcaVar.h;
                float f5 = wbaVar6.b;
                float abs = wbaVar6.c - Math.abs(wbaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                wba wbaVar7 = gcaVar.h;
                float f6 = wbaVar7.i;
                float f7 = wbaVar7.j;
                wbaVar7.i = f6;
                wbaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                wba wbaVar8 = gcaVar.h;
                this.d = wbaVar8.b;
                this.e = wbaVar8.c;
                break;
        }
    }

    @Override // fca
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        gca gcaVar = this.g;
        switch (b) {
            case 0:
                wba wbaVar = gcaVar.h;
                double atan2 = Math.atan2(wbaVar.c - wbaVar.j, wbaVar.b - wbaVar.i) + 1.5707963267948966d;
                wba wbaVar2 = gcaVar.h;
                float a = (o3i.a(wbaVar2.b, wbaVar2.c, wbaVar2.i, wbaVar2.j) * 5.5f) / 2.0f;
                wba wbaVar3 = gcaVar.h;
                float f3 = wbaVar3.b;
                float f4 = wbaVar3.c;
                gcaVar.getClass();
                wbaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                wba wbaVar4 = gcaVar.h;
                float a2 = o3i.a(wbaVar4.b, wbaVar4.c, f, f2);
                wbaVar4.e = a2;
                wbaVar4.d = a2;
                return;
            case 2:
                wba wbaVar5 = gcaVar.h;
                float a3 = o3i.a(wbaVar5.b, wbaVar5.c, f, f2);
                wbaVar5.e = a3;
                wbaVar5.d = a3;
                gcaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                gcaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < gcaVar.m.size()) {
                    fca fcaVar = (fca) gcaVar.m.get(i);
                    if (fcaVar instanceof eca) {
                        fcaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                wba wbaVar6 = gcaVar.h;
                wbaVar6.i = f;
                wbaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = wbaVar6.c;
                float f6 = wbaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = wbaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - wbaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + wbaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = wbaVar6.b;
                float f12 = wbaVar6.d;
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
                wbaVar6.i = f;
                wbaVar6.j = f2;
                return;
        }
        while (i < gcaVar.m.size()) {
            fca fcaVar2 = (fca) gcaVar.m.get(i);
            if (fcaVar2 != this) {
                fcaVar2.a();
            }
            i++;
        }
        wba wbaVar7 = gcaVar.h;
        wbaVar7.b = f;
        wbaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ cca(gca gcaVar, byte b) {
        this.f = b;
        this.g = gcaVar;
    }
}
