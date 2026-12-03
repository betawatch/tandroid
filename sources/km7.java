// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm7 b;

    public /* synthetic */ km7(rm7 rm7Var, byte b) {
        this.a = b;
        this.b = rm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rm7 rm7Var = this.b;
        switch (b) {
            case 0:
                rm7Var.dismiss();
                break;
            case 1:
                rm7Var.W0(true, false);
                break;
            default:
                rm7Var.W0(true, false);
                break;
        }
    }
}
