// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ tia(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                yjaVar.r2 = true;
                it4 it4Var = yjaVar.p2;
                it4Var.r.setText("");
                ol.F3(it4Var.r);
                break;
            default:
                qk6 qk6Var = new qk6((byte) 24);
                if (!yjaVar.d) {
                    qk6Var.run();
                    break;
                } else {
                    it4 it4Var2 = yjaVar.p2;
                    if (it4Var2 != null) {
                        ol.u1(it4Var2.r);
                    }
                    ol.e3(qk6Var, 300L);
                    break;
                }
        }
    }
}
