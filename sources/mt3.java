// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot3 b;
    public final /* synthetic */ pt3 c;

    public /* synthetic */ mt3(ot3 ot3Var, pt3 pt3Var, byte b) {
        this.a = b;
        this.b = ot3Var;
        this.c = pt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pt3 pt3Var = this.c;
        ot3 ot3Var = this.b;
        switch (b) {
            case 0:
                pt3Var.I(ot3Var.a, ot3Var.b);
                break;
            default:
                pt3Var.y(ot3Var.a, ot3Var.b);
                break;
        }
    }
}
