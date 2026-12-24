// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class k53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l53 b;
    public final /* synthetic */ l33 c;

    public /* synthetic */ k53(l53 l53Var, l33 l33Var, byte b) {
        this.a = b;
        this.b = l53Var;
        this.c = l33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l33 l33Var = this.c;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = l53Var.f;
                if (w43Var != null) {
                    w43Var.b(l33Var);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            case 1:
                w43 w43Var2 = l53Var.f;
                if (w43Var2 != null) {
                    w43Var2.b(l33Var);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var3 = l53Var.f;
                if (w43Var3 != null) {
                    w43Var3.b(l33Var);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
        }
    }
}
