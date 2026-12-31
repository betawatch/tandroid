// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l00 b;

    public /* synthetic */ hp1(l00 l00Var, byte b) {
        this.a = b;
        this.b = l00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l00 l00Var = this.b;
        switch (b) {
            case 0:
                pm.J3(l00Var);
                break;
            default:
                hm8 hm8Var = (hm8) l00Var.j2;
                hc2 hc2Var = hm8Var.n;
                if (hc2Var != null && hc2Var.getDelegate() != null) {
                    hm8Var.n.getDelegate().m1(hm8Var.n, false);
                    break;
                }
                break;
        }
    }
}
