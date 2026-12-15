// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p53 b;
    public final /* synthetic */ o33 c;

    public /* synthetic */ o53(p53 p53Var, o33 o33Var, byte b) {
        this.a = b;
        this.b = p53Var;
        this.c = o33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o33 o33Var = this.c;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = p53Var.f;
                if (a53Var != null) {
                    a53Var.M(o33Var);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            case 1:
                a53 a53Var2 = p53Var.f;
                if (a53Var2 != null) {
                    a53Var2.M(o33Var);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var3 = p53Var.f;
                if (a53Var3 != null) {
                    a53Var3.M(o33Var);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
        }
    }
}
