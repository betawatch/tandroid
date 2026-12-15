// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j05 b;

    public /* synthetic */ h05(j05 j05Var, byte b) {
        this.a = b;
        this.b = j05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j05 j05Var = this.b;
        switch (b) {
            case 0:
                j05Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + j05Var.h;
                om3 om3Var = new om3(io4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new u64(j05Var, str, (byte) 5);
                j05Var.e.presentFragment(om3Var);
                ((k05) j05Var).r.dismiss();
                break;
        }
    }
}
