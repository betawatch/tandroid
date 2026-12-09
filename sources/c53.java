// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class c53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d53 b;
    public final /* synthetic */ d33 c;

    public /* synthetic */ c53(d53 d53Var, d33 d33Var, byte b) {
        this.a = b;
        this.b = d53Var;
        this.c = d33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d33 d33Var = this.c;
        d53 d53Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = d53Var.f;
                if (p43Var != null) {
                    p43Var.F(d33Var);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            case 1:
                p43 p43Var2 = d53Var.f;
                if (p43Var2 != null) {
                    p43Var2.F(d33Var);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var3 = d53Var.f;
                if (p43Var3 != null) {
                    p43Var3.F(d33Var);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
        }
    }
}
