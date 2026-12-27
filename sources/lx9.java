// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lx9(uy9 uy9Var, int i, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.n4(i);
                break;
            case 1:
                uy9Var.m4(i);
                break;
            case 2:
                uy9Var.o4(i);
                break;
            default:
                uy9Var.scrollBy(0, i);
                break;
        }
    }
}
