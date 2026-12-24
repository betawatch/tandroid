// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class i53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l53 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ i53(l53 l53Var, Throwable th, byte b) {
        this.a = b;
        this.b = l53Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = l53Var.f;
                if (w43Var != null) {
                    w43Var.b(new h43(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = l53Var.f;
                if (w43Var2 != null) {
                    w43Var2.b(new k33(th.getMessage(), (byte) 2));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
        }
    }
}
