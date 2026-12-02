// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class bw7 implements h66, gb1 {
    public final c66 a;
    public final as4 b;
    public cw7 c;
    public final /* synthetic */ dw7 d;

    public bw7(dw7 dw7Var, c66 c66Var, as4 as4Var) {
        as4Var.getClass();
        this.d = dw7Var;
        this.a = c66Var;
        this.b = as4Var;
        c66Var.a(this);
    }

    @Override // h66
    public final void b(k66 k66Var, a66 a66Var) {
        if (a66Var == a66.ON_START) {
            dw7 dw7Var = this.d;
            js jsVar = dw7Var.b;
            as4 as4Var = this.b;
            jsVar.addLast(as4Var);
            cw7 cw7Var = new cw7(dw7Var, as4Var);
            as4Var.b.add(cw7Var);
            dw7Var.c();
            as4Var.c = new m13(0, dw7Var, dw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = cw7Var;
            return;
        }
        if (a66Var != a66.ON_STOP) {
            if (a66Var == a66.ON_DESTROY) {
                cancel();
            }
        } else {
            cw7 cw7Var2 = this.c;
            if (cw7Var2 != null) {
                cw7Var2.cancel();
            }
        }
    }

    @Override // gb1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        cw7 cw7Var = this.c;
        if (cw7Var != null) {
            cw7Var.cancel();
        }
        this.c = null;
    }
}
