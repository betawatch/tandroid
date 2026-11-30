// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es5 b;
    public final /* synthetic */ o48 c;

    public /* synthetic */ cs5(es5 es5Var, o48 o48Var, byte b) {
        this.a = b;
        this.b = es5Var;
        this.c = o48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o48 o48Var = this.c;
        es5 es5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new cs5(es5Var, o48Var, (byte) 1));
                break;
            default:
                es5Var.i = o48Var.a;
                break;
        }
    }
}
