// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class p33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t33 b;
    public final /* synthetic */ x23 c;

    public /* synthetic */ p33(t33 t33Var, x23 x23Var, byte b) {
        this.a = b;
        this.b = t33Var;
        this.c = x23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        t33 t33Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = t33Var.f;
                if (j43Var != null) {
                    j43Var.F(obj);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = t33Var.f;
                if (j43Var2 == null) {
                    dw5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new w23("No provider data returned", (byte) 2);
                }
                j43Var2.F(obj);
                return;
        }
    }
}
