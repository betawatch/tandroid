// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iua extends kua {
    public final /* synthetic */ byte f;
    public final /* synthetic */ hua g;
    public final /* synthetic */ lua h;

    public /* synthetic */ iua(lua luaVar, hua huaVar, byte b) {
        this.f = b;
        this.h = luaVar;
        this.g = huaVar;
    }

    @Override // kua
    public final void a() {
        byte b = this.f;
        lua luaVar = this.h;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                float f = cuaVar.i;
                float f2 = cuaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                cua cuaVar2 = luaVar.h;
                float f3 = cuaVar2.d;
                float f4 = cuaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // kua
    public final void b(float f, float f2) {
        byte b = this.f;
        hua huaVar = this.g;
        lua luaVar = this.h;
        switch (b) {
            case 0:
                cua cuaVar = luaVar.h;
                cuaVar.i = f;
                cuaVar.j = f2;
                this.d = f;
                this.e = f2;
                huaVar.a();
                break;
            default:
                cua cuaVar2 = luaVar.h;
                cuaVar2.d = f;
                cuaVar2.e = f2;
                this.d = f;
                this.e = f2;
                huaVar.a();
                break;
        }
    }
}
