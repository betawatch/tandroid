// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class n25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n25(wz3 wz3Var, int i, byte b) {
        this.a = b;
        this.b = wz3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wz3 wz3Var = this.b;
        switch (b) {
            case 0:
                mz6 mz6Var = ((p25) ((un3) wz3Var.f).d).d;
                if (mz6Var != null) {
                    mz6Var.j(i);
                    break;
                }
                break;
            default:
                mz6 mz6Var2 = ((p25) ((un3) wz3Var.f).d).d;
                if (mz6Var2 != null) {
                    mz6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
