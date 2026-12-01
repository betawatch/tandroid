// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class aw7 implements i66, gb1 {
    public final d66 a;
    public final bs4 b;
    public bw7 c;
    public final /* synthetic */ cw7 d;

    public aw7(cw7 cw7Var, d66 d66Var, bs4 bs4Var) {
        bs4Var.getClass();
        this.d = cw7Var;
        this.a = d66Var;
        this.b = bs4Var;
        d66Var.a(this);
    }

    @Override // i66
    public final void b(l66 l66Var, b66 b66Var) {
        if (b66Var == b66.ON_START) {
            cw7 cw7Var = this.d;
            js jsVar = cw7Var.b;
            bs4 bs4Var = this.b;
            jsVar.addLast(bs4Var);
            bw7 bw7Var = new bw7(cw7Var, bs4Var);
            bs4Var.b.add(bw7Var);
            cw7Var.c();
            bs4Var.c = new m13(0, cw7Var, cw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = bw7Var;
            return;
        }
        if (b66Var != b66.ON_STOP) {
            if (b66Var == b66.ON_DESTROY) {
                cancel();
            }
        } else {
            bw7 bw7Var2 = this.c;
            if (bw7Var2 != null) {
                bw7Var2.cancel();
            }
        }
    }

    @Override // gb1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        bw7 bw7Var = this.c;
        if (bw7Var != null) {
            bw7Var.cancel();
        }
        this.c = null;
    }
}
