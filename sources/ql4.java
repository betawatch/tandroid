// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ql4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl4 b;
    public final /* synthetic */ kk9 c;

    public /* synthetic */ ql4(vl4 vl4Var, kk9 kk9Var, byte b) {
        this.a = b;
        this.b = vl4Var;
        this.c = kk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kk9 kk9Var = this.c;
        vl4 vl4Var = this.b;
        vl4Var.getClass();
        switch (b) {
            case 0:
                hm.d3(new ql4(vl4Var, kk9Var, (byte) 1), 320L);
                break;
            default:
                kk9Var.a(new gl3(vl4Var, (byte) 9));
                break;
        }
    }
}
