// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg9 b;

    public /* synthetic */ dg9(gg9 gg9Var, byte b) {
        this.a = b;
        this.b = gg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gg9 gg9Var = this.b;
        switch (b) {
            case 0:
                gg9Var.Z0();
                break;
            default:
                gg9Var.d2.O(true);
                hm.d3(new dg9(gg9Var, (byte) 0), 150L);
                break;
        }
    }
}
