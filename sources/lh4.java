// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ lh4(nh4 nh4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = nh4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        nh4 nh4Var = this.b;
        switch (b) {
            case 0:
                nh4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                nh4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
