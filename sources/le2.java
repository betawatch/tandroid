// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ le2(te2 te2Var, long j, byte b) {
        this.a = b;
        this.b = te2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                te2Var.n = j;
                te2Var.r = true;
                te2Var.d0();
                break;
            default:
                te2Var.i0(j);
                break;
        }
    }
}
