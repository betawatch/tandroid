// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class u43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x43 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ u43(x43 x43Var, Throwable th, byte b) {
        this.a = b;
        this.b = x43Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        x43 x43Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = x43Var.f;
                if (j43Var != null) {
                    j43Var.F(new u33(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = x43Var.f;
                if (j43Var2 != null) {
                    j43Var2.F(new w23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
        }
    }
}
