// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go9 b;

    public /* synthetic */ bo9(go9 go9Var, byte b) {
        this.a = b;
        this.b = go9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        go9 go9Var = this.b;
        switch (b) {
            case 0:
                go9Var.U0();
                break;
            default:
                go9Var.d2.O(true);
                bm.h3(new bo9(go9Var, (byte) 0), 150L);
                break;
        }
    }
}
