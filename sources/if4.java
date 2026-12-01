// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class if4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ if4(kf4 kf4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = kf4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                kf4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                kf4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
