// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ lw9(uj9 uj9Var, Exception exc, byte b) {
        this.a = b;
        this.b = uj9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        uj9 uj9Var = this.b;
        switch (b) {
            case 0:
                ((ww9) uj9Var.b).h(exc);
                break;
            default:
                ww9 ww9Var = (ww9) uj9Var.b;
                ww9Var.m.a("recording segment interrupted in state=".concat(gp9.A(ww9Var.b0)), exc);
                int i = ww9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        ww9Var.E = true;
                        break;
                    }
                } else {
                    ww9Var.q();
                    break;
                }
                break;
        }
    }
}
