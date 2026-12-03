// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on8 b;

    public /* synthetic */ gn8(on8 on8Var, boolean z) {
        this.a = (byte) 0;
        this.b = on8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        on8 on8Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new gn8(on8Var, (byte) 3));
                ld2 ld2Var = on8Var.M;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    ld2 ld2Var2 = on8Var.M;
                    ld2Var2.g6 = null;
                    ld2Var2.invalidate();
                }
                uu1 uu1Var = on8Var.f0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    on8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                on8Var.b(false);
                break;
            case 2:
                on8Var.b(false);
                break;
            default:
                on8Var.c();
                break;
        }
    }

    public /* synthetic */ gn8(on8 on8Var, byte b) {
        this.a = b;
        this.b = on8Var;
    }
}
