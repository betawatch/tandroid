// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k05 b;

    public /* synthetic */ i05(k05 k05Var, byte b) {
        this.a = b;
        this.b = k05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k05 k05Var = this.b;
        switch (b) {
            case 0:
                k05Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + k05Var.h;
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new v64(k05Var, str, (byte) 5);
                k05Var.e.presentFragment(om3Var);
                ((l05) k05Var).r.dismiss();
                break;
        }
    }
}
