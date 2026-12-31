// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt5 b;

    public /* synthetic */ gt5(jt5 jt5Var, byte b) {
        this.a = b;
        this.b = jt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt5 jt5Var = this.b;
        switch (b) {
            case 0:
                c21 c21Var = jt5Var.A;
                if (c21Var != null) {
                    jt5Var.a.g(c21Var);
                    jt5Var.A = null;
                    break;
                }
                break;
            default:
                jt5Var.a(null, true, null);
                break;
        }
    }
}
