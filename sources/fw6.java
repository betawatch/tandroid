// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ fw6(qy6 qy6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = qy6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                qy6Var.x0[z ? 1 : 0] = false;
                qy6Var.y0[z ? 1 : 0] = true;
                qy6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
