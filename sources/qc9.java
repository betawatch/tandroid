// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qc9(tc9 tc9Var, int i, byte b) {
        this.a = b;
        this.b = tc9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tc9 tc9Var = this.b;
        switch (b) {
            case 0:
                tc9Var.b.f(i, tc9Var.d.i(i));
                break;
            default:
                tc9Var.b.f(i, tc9Var.d.i(i));
                break;
        }
    }
}
