// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ zj0 d;

    public /* synthetic */ pj0(zj0 zj0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = zj0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        zj0 zj0Var = this.d;
        switch (b) {
            case 0:
                kk0 kk0Var = zj0Var.m0;
                vzd vzdVar = kk0Var.c;
                if (vzdVar == null) {
                    vzdVar = new hk0();
                    kk0Var.c = vzdVar;
                }
                vzdVar.a(i, charSequence);
                break;
            default:
                zj0Var.U(i, charSequence);
                break;
        }
    }
}
