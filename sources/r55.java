// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t55 b;

    public /* synthetic */ r55(t55 t55Var, byte b) {
        this.a = b;
        this.b = t55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t55 t55Var = this.b;
        switch (b) {
            case 0:
                t55Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + t55Var.h;
                gq3 gq3Var = new gq3(rl4.k(3, "onlySelect", "dialogsType", true));
                gq3Var.H2 = new x44(t55Var, str, (byte) 6);
                t55Var.e.presentFragment(gq3Var);
                ((u55) t55Var).r.dismiss();
                break;
        }
    }
}
