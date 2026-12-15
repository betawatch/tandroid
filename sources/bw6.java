// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class bw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ bw6(my6 my6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                my6Var.x0[z ? 1 : 0] = false;
                my6Var.y0[z ? 1 : 0] = true;
                my6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
