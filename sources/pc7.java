// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed7 b;

    public /* synthetic */ pc7(ed7 ed7Var, byte b) {
        this.a = b;
        this.b = ed7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ed7 ed7Var = this.b;
        switch (b) {
            case 0:
                ed7Var.l();
                break;
            case 1:
                ed7Var.getClass();
                eza.f(false);
                eza ezaVar = ed7Var.i0;
                if (ezaVar != null) {
                    ezaVar.b(ed7Var.F);
                }
                bm.f3(new pc7(ed7Var, b2));
                break;
            case 2:
                eza.f(false);
                eza ezaVar2 = ed7Var.i0;
                if (ezaVar2 != null) {
                    ezaVar2.b(ed7Var.F);
                }
                bm.f3(new pc7(ed7Var, (byte) 3));
                break;
            default:
                ed7Var.k();
                break;
        }
    }
}
