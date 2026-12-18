// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n45 b;

    public /* synthetic */ l45(n45 n45Var, byte b) {
        this.a = b;
        this.b = n45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n45 n45Var = this.b;
        switch (b) {
            case 0:
                n45Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + n45Var.h;
                bp3 bp3Var = new bp3(nk4.k(3, "onlySelect", "dialogsType", true));
                bp3Var.H2 = new p34(n45Var, str, (byte) 6);
                n45Var.e.presentFragment(bp3Var);
                ((o45) n45Var).r.dismiss();
                break;
        }
    }
}
