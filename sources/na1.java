// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa1 b;

    public /* synthetic */ na1(pa1 pa1Var, byte b) {
        this.a = b;
        this.b = pa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa1 pa1Var = this.b;
        switch (b) {
            case 0:
                pa1Var.x = false;
                pa1Var.c();
                break;
            default:
                pa1Var.a.setVisibility(4);
                break;
        }
    }
}
