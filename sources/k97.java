// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z97 b;

    public /* synthetic */ k97(z97 z97Var, byte b) {
        this.a = b;
        this.b = z97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                z97Var.l();
                break;
            case 1:
                z97Var.getClass();
                lua.f(false);
                lua luaVar = z97Var.i0;
                if (luaVar != null) {
                    luaVar.b(z97Var.F);
                }
                gl.d3(new k97(z97Var, b2));
                break;
            case 2:
                lua.f(false);
                lua luaVar2 = z97Var.i0;
                if (luaVar2 != null) {
                    luaVar2.b(z97Var.F);
                }
                gl.d3(new k97(z97Var, (byte) 3));
                break;
            default:
                z97Var.k();
                break;
        }
    }
}
