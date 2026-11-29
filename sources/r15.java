// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class r15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r15(tz3 tz3Var, int i, byte b) {
        this.a = b;
        this.b = tz3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tz3 tz3Var = this.b;
        switch (b) {
            case 0:
                gy6 gy6Var = ((t15) ((wn3) tz3Var.f).d).d;
                if (gy6Var != null) {
                    gy6Var.j(i);
                    break;
                }
                break;
            default:
                gy6 gy6Var2 = ((t15) ((wn3) tz3Var.f).d).d;
                if (gy6Var2 != null) {
                    gy6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
