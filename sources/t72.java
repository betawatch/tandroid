// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ t72(p82 p82Var, int i, byte b) {
        this.a = b;
        this.b = p82Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.v0(i, null);
                break;
            case 1:
                p82Var.r0(i);
                break;
            default:
                p82Var.v0(i, null);
                break;
        }
    }
}
