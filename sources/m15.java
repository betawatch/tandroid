// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o15 b;

    public /* synthetic */ m15(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + o15Var.h;
                an3 an3Var = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
                an3Var.H2 = new jx3(o15Var, str, (byte) 7);
                o15Var.e.presentFragment(an3Var);
                ((p15) o15Var).r.dismiss();
                break;
        }
    }
}
