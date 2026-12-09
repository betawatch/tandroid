// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw3 b;

    public /* synthetic */ g92(lw3 lw3Var, byte b) {
        this.a = b;
        this.b = lw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lw3 lw3Var = this.b;
        switch (b) {
            case 0:
                kw3 kw3Var = lw3Var.d;
                kw3Var.requestFocus();
                bm.H3(kw3Var);
                break;
            default:
                bm.w1(lw3Var.d);
                break;
        }
    }
}
