// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s43 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ p43(s43 s43Var, Throwable th, byte b) {
        this.a = b;
        this.b = s43Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        s43 s43Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = s43Var.f;
                if (d43Var != null) {
                    d43Var.r(new o33(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = s43Var.f;
                if (d43Var2 != null) {
                    d43Var2.r(new s23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
        }
    }
}
