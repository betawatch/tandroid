// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mz7 implements y86, dc1 {
    public final t86 a;
    public final mt4 b;
    public nz7 c;
    public final /* synthetic */ oz7 d;

    public mz7(oz7 oz7Var, t86 t86Var, mt4 mt4Var) {
        mt4Var.getClass();
        this.d = oz7Var;
        this.a = t86Var;
        this.b = mt4Var;
        t86Var.a(this);
    }

    @Override // y86
    public final void b(b96 b96Var, r86 r86Var) {
        if (r86Var == r86.ON_START) {
            oz7 oz7Var = this.d;
            jt jtVar = oz7Var.b;
            mt4 mt4Var = this.b;
            jtVar.addLast(mt4Var);
            nz7 nz7Var = new nz7(oz7Var, mt4Var);
            mt4Var.b.add(nz7Var);
            oz7Var.c();
            mt4Var.c = new p23(0, oz7Var, oz7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = nz7Var;
            return;
        }
        if (r86Var != r86.ON_STOP) {
            if (r86Var == r86.ON_DESTROY) {
                cancel();
            }
        } else {
            nz7 nz7Var2 = this.c;
            if (nz7Var2 != null) {
                nz7Var2.cancel();
            }
        }
    }

    @Override // dc1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        nz7 nz7Var = this.c;
        if (nz7Var != null) {
            nz7Var.cancel();
        }
        this.c = null;
    }
}
