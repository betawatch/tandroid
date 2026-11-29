// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ oe4(qe4 qe4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                qe4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
