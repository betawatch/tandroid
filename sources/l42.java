// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n42 b;

    public /* synthetic */ l42(n42 n42Var, byte b) {
        this.a = b;
        this.b = n42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n42 n42Var = this.b;
        switch (b) {
            case 0:
                if (n42Var.f != null) {
                    n42Var.w = gwb.k(new StringBuilder("+"), n42Var.f.phone, qe8.g());
                    n42Var.s = n42Var.f;
                    am.f3(new l42(n42Var, (byte) 1));
                    break;
                }
                break;
            default:
                n42Var.c.l(n42Var.w, false);
                break;
        }
    }
}
