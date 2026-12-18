// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jua extends kua {
    public final cua f;
    public final float g;
    public final float h;
    public final /* synthetic */ lua i;

    public jua(lua luaVar, cua cuaVar, boolean z, boolean z2) {
        this.i = luaVar;
        this.b = false;
        this.f = cuaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // kua
    public final void a() {
        cua cuaVar = this.f;
        if (cuaVar != null) {
            float f = (this.g * cuaVar.d) + cuaVar.b;
            float f2 = (this.h * cuaVar.e) + cuaVar.c;
            lua luaVar = this.i;
            luaVar.c(f, f2, true);
            float[] fArr = luaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // kua
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        cua cuaVar = this.f;
        float f3 = ((-this.g) * cuaVar.d) + cuaVar.b;
        float f4 = ((-this.h) * cuaVar.e) + cuaVar.c;
        lua luaVar = this.i;
        luaVar.c(f, f2, false);
        luaVar.c(f3, f4, true);
        float[] fArr = luaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - cuaVar.h;
        double cos = Math.cos(atan2) * cff.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * cff.a(f, f2, f5, f6);
        cuaVar.d = ((float) Math.abs(cos)) / 2.0f;
        cuaVar.e = ((float) Math.abs(sin)) / 2.0f;
        cuaVar.b = (f + f5) / 2.0f;
        cuaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < luaVar.m.size(); i++) {
            ((kua) luaVar.m.get(i)).a();
        }
    }
}
