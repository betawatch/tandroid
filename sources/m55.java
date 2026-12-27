// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o55 b;

    public /* synthetic */ m55(o55 o55Var, byte b) {
        this.a = b;
        this.b = o55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o55 o55Var = this.b;
        switch (b) {
            case 0:
                o55Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + o55Var.h;
                zp3 zp3Var = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
                zp3Var.H2 = new j04(o55Var, str, (byte) 7);
                o55Var.e.presentFragment(zp3Var);
                ((p55) o55Var).r.dismiss();
                break;
        }
    }
}
