// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l26 d;

    public /* synthetic */ ke6(ue6 ue6Var, String str, l26 l26Var, byte b) {
        this.a = b;
        this.b = ue6Var;
        this.c = str;
        this.d = l26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        l26 l26Var = this.d;
        String str = this.c;
        ue6 ue6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ke6(ue6Var, str, l26Var, b2));
                break;
            default:
                fg7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                l26Var.run();
                ue6Var.Q = false;
                break;
        }
    }
}
