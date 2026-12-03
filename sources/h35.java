// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class h35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ h35(r04 r04Var, int i, byte b) {
        this.a = b;
        this.b = r04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                f07 f07Var = ((j35) ((no3) r04Var.f).d).d;
                if (f07Var != null) {
                    f07Var.j(i);
                    break;
                }
                break;
            default:
                f07 f07Var2 = ((j35) ((no3) r04Var.f).d).d;
                if (f07Var2 != null) {
                    f07Var2.k(i);
                    break;
                }
                break;
        }
    }
}
