// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class l50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v37 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ l50(v37 v37Var, Exception exc, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        v37 v37Var = this.b;
        switch (b) {
            case 0:
                q50 q50Var = (q50) v37Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1029, new ec3(U, exc, (byte) 9));
                break;
            default:
                q50 q50Var2 = (q50) v37Var.c;
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) q50Var2).a.s;
                al U2 = ic3Var2.U();
                ic3Var2.V(U2, 1014, new hc3(U2, exc, (byte) 1));
                break;
        }
    }
}
