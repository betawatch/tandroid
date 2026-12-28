// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n15 b;

    public /* synthetic */ l15(n15 n15Var, byte b) {
        this.a = b;
        this.b = n15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n15 n15Var = this.b;
        switch (b) {
            case 0:
                n15Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + n15Var.h;
                zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                zm3Var.H2 = new ix3(n15Var, str, (byte) 7);
                n15Var.e.presentFragment(zm3Var);
                ((o15) n15Var).r.dismiss();
                break;
        }
    }
}
