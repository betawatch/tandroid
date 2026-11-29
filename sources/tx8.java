// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tx8(vx8 vx8Var, int i, byte b) {
        this.a = b;
        this.b = vx8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vx8 vx8Var = this.b;
        switch (b) {
            case 0:
                vx8Var.b.e(i, vx8Var.d.i(i));
                break;
            default:
                vx8Var.b.e(i, vx8Var.d.i(i));
                break;
        }
    }
}
