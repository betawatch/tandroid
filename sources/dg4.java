// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ dg4(fg4 fg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = fg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                fg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                fg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
