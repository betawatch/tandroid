// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ m26 d;

    public /* synthetic */ le6(ve6 ve6Var, String str, m26 m26Var, byte b) {
        this.a = b;
        this.b = ve6Var;
        this.c = str;
        this.d = m26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        m26 m26Var = this.d;
        String str = this.c;
        ve6 ve6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new le6(ve6Var, str, m26Var, b2));
                break;
            default:
                fg7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                m26Var.run();
                ve6Var.Q = false;
                break;
        }
    }
}
