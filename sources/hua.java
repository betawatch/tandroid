// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hua extends kua {
    public final /* synthetic */ byte f;
    public final /* synthetic */ lua g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hua(lua luaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = luaVar;
    }

    @Override // kua
    public final void a() {
        byte b = this.f;
        lua luaVar = this.g;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                double atan2 = Math.atan2(cuaVar.c - cuaVar.j, cuaVar.b - cuaVar.i) + 3.141592653589793d;
                cua cuaVar2 = luaVar.h;
                double d = cuaVar2.k / 5.5f;
                float cos = cuaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = luaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                cua cuaVar3 = luaVar.h;
                float f = cuaVar3.b + cuaVar3.d;
                float f2 = cuaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                cua cuaVar4 = luaVar.h;
                float min = Math.min(cuaVar4.d, cuaVar4.e);
                cua cuaVar5 = luaVar.h;
                float f3 = (0.95105654f * min) + cuaVar5.b;
                float f4 = ((-0.309017f) * min) + cuaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                cua cuaVar6 = luaVar.h;
                float f5 = cuaVar6.b;
                float abs = cuaVar6.c - Math.abs(cuaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                cua cuaVar7 = luaVar.h;
                float f6 = cuaVar7.i;
                float f7 = cuaVar7.j;
                cuaVar7.i = f6;
                cuaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                cua cuaVar8 = luaVar.h;
                this.d = cuaVar8.b;
                this.e = cuaVar8.c;
                break;
        }
    }

    @Override // kua
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        lua luaVar = this.g;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                double atan2 = Math.atan2(cuaVar.c - cuaVar.j, cuaVar.b - cuaVar.i) + 1.5707963267948966d;
                cua cuaVar2 = luaVar.h;
                float a = (cff.a(cuaVar2.b, cuaVar2.c, cuaVar2.i, cuaVar2.j) * 5.5f) / 2.0f;
                cua cuaVar3 = luaVar.h;
                float f3 = cuaVar3.b;
                float f4 = cuaVar3.c;
                luaVar.getClass();
                cuaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                cua cuaVar4 = luaVar.h;
                float a2 = cff.a(cuaVar4.b, cuaVar4.c, f, f2);
                cuaVar4.e = a2;
                cuaVar4.d = a2;
                return;
            case 2:
                cua cuaVar5 = luaVar.h;
                float a3 = cff.a(cuaVar5.b, cuaVar5.c, f, f2);
                cuaVar5.e = a3;
                cuaVar5.d = a3;
                luaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                luaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < luaVar.m.size()) {
                    kua kuaVar = (kua) luaVar.m.get(i);
                    if (kuaVar instanceof jua) {
                        kuaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                cua cuaVar6 = luaVar.h;
                cuaVar6.i = f;
                cuaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = cuaVar6.c;
                float f6 = cuaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = cuaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - cuaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + cuaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = cuaVar6.b;
                float f12 = cuaVar6.d;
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
                cuaVar6.i = f;
                cuaVar6.j = f2;
                return;
        }
        while (i < luaVar.m.size()) {
            kua kuaVar2 = (kua) luaVar.m.get(i);
            if (kuaVar2 != this) {
                kuaVar2.a();
            }
            i++;
        }
        cua cuaVar7 = luaVar.h;
        cuaVar7.b = f;
        cuaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ hua(lua luaVar, byte b) {
        this.f = b;
        this.g = luaVar;
    }
}
