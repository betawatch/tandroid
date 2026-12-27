// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n55 b;

    public /* synthetic */ l55(n55 n55Var, byte b) {
        this.a = b;
        this.b = n55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n55 n55Var = this.b;
        switch (b) {
            case 0:
                n55Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + n55Var.h;
                yp3 yp3Var = new yp3(jl4.k(3, "onlySelect", "dialogsType", true));
                yp3Var.H2 = new i04(n55Var, str, (byte) 7);
                n55Var.e.presentFragment(yp3Var);
                ((o55) n55Var).r.dismiss();
                break;
        }
    }
}
