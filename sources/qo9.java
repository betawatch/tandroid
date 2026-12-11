// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qo9(cq9 cq9Var, int i, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                cq9Var.l4(i);
                break;
            case 1:
                cq9Var.k4(i);
                break;
            case 2:
                cq9Var.m4(i);
                break;
            default:
                cq9Var.scrollBy(0, i);
                break;
        }
    }
}
