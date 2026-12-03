// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf9 b;

    public /* synthetic */ tf9(uf9 uf9Var, byte b) {
        this.a = b;
        this.b = uf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uf9 uf9Var = this.b;
        switch (b) {
            case 0:
                wf9 wf9Var = uf9Var.b.d;
                if (wf9Var != null) {
                    wf9Var.postRunnable(wf9Var.x);
                    break;
                }
                break;
            case 1:
                wf9 wf9Var2 = uf9Var.b.d;
                if (wf9Var2 != null) {
                    wf9Var2.postRunnable(wf9Var2.x);
                    break;
                }
                break;
            default:
                yf9 yf9Var = uf9Var.b;
                wf9 wf9Var3 = yf9Var.d;
                wf9Var3.getClass();
                wf9Var3.postRunnable(new vf9(wf9Var3, (byte) 1));
                yf9Var.d = null;
                break;
        }
    }
}
