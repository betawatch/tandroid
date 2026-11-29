// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn7 b;

    public /* synthetic */ qn7(xn7 xn7Var, byte b) {
        this.a = b;
        this.b = xn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xn7 xn7Var = this.b;
        switch (b) {
            case 0:
                hm.t1(xn7Var.l1);
                break;
            default:
                hm.E3(xn7Var.m1.getEditText());
                break;
        }
    }
}
