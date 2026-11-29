// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wr5 b;
    public final /* synthetic */ r38 c;

    public /* synthetic */ ur5(wr5 wr5Var, r38 r38Var, byte b) {
        this.a = b;
        this.b = wr5Var;
        this.c = r38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r38 r38Var = this.c;
        wr5 wr5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new ur5(wr5Var, r38Var, (byte) 1));
                break;
            default:
                wr5Var.i = r38Var.a;
                break;
        }
    }
}
