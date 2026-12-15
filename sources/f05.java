// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h05 b;

    public /* synthetic */ f05(h05 h05Var, byte b) {
        this.a = b;
        this.b = h05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h05 h05Var = this.b;
        switch (b) {
            case 0:
                h05Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + h05Var.h;
                nm3 nm3Var = new nm3(go4.j(3, "onlySelect", "dialogsType", true));
                nm3Var.E2 = new s64(h05Var, str, (byte) 5);
                h05Var.e.presentFragment(nm3Var);
                ((i05) h05Var).r.dismiss();
                break;
        }
    }
}
