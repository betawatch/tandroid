// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m05 b;

    public /* synthetic */ k05(m05 m05Var, byte b) {
        this.a = b;
        this.b = m05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m05 m05Var = this.b;
        switch (b) {
            case 0:
                m05Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + m05Var.h;
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new v64(m05Var, str, (byte) 5);
                m05Var.e.presentFragment(om3Var);
                ((n05) m05Var).r.dismiss();
                break;
        }
    }
}
