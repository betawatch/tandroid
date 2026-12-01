// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy4 b;

    public /* synthetic */ ey4(gy4 gy4Var, byte b) {
        this.a = b;
        this.b = gy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gy4 gy4Var = this.b;
        switch (b) {
            case 0:
                gy4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + gy4Var.h;
                yk3 yk3Var = new yk3(of4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new d54(gy4Var, str, (byte) 4);
                gy4Var.e.presentFragment(yk3Var);
                ((hy4) gy4Var).r.dismiss();
                break;
        }
    }
}
