// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nm9(xn9 xn9Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.l4(i);
                break;
            case 1:
                xn9Var.k4(i);
                break;
            case 2:
                xn9Var.m4(i);
                break;
            default:
                xn9Var.scrollBy(0, i);
                break;
        }
    }
}
