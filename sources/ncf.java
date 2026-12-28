// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ncf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj9 b;
    public final /* synthetic */ tb3 c;

    public /* synthetic */ ncf(cj9 cj9Var, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = cj9Var;
        this.c = tb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cj9 cj9Var = this.b;
                tb3 tb3Var = this.c;
                pcf pcfVar = (pcf) cj9Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) pcfVar).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1015, new ec3(U, tb3Var, (byte) 28));
                break;
            default:
                cj9 cj9Var2 = this.b;
                tb3 tb3Var2 = this.c;
                synchronized (tb3Var2) {
                }
                pcf pcfVar2 = (pcf) cj9Var2.c;
                String str2 = t7f.a;
                ea4 ea4Var = ((y94) pcfVar2).a;
                ic3 ic3Var2 = ea4Var.s;
                al R = ic3Var2.R((a67) ic3Var2.d.e);
                ic3Var2.V(R, 1020, new zn2(R, tb3Var2, (byte) 18));
                ea4Var.S = null;
                break;
        }
    }
}
