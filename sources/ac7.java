// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc7 b;

    public /* synthetic */ ac7(pc7 pc7Var, byte b) {
        this.a = b;
        this.b = pc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        pc7 pc7Var = this.b;
        switch (b) {
            case 0:
                pc7Var.l();
                break;
            case 1:
                pc7Var.getClass();
                vxa.f(false);
                vxa vxaVar = pc7Var.i0;
                if (vxaVar != null) {
                    vxaVar.b(pc7Var.F);
                }
                bm.f3(new ac7(pc7Var, b2));
                break;
            case 2:
                vxa.f(false);
                vxa vxaVar2 = pc7Var.i0;
                if (vxaVar2 != null) {
                    vxaVar2.b(pc7Var.F);
                }
                bm.f3(new ac7(pc7Var, (byte) 3));
                break;
            default:
                pc7Var.k();
                break;
        }
    }
}
