// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ fi4(hi4 hi4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = hi4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                hi4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
