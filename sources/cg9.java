// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg9 b;

    public /* synthetic */ cg9(fg9 fg9Var, byte b) {
        this.a = b;
        this.b = fg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fg9 fg9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = fg9Var.c;
                if (!yf9Var.k.isEmpty()) {
                    yf9Var.k.clear();
                    yf9Var.p();
                    break;
                }
                break;
            case 1:
                yf9 yf9Var2 = fg9Var.c;
                if (!yf9Var2.l.isEmpty()) {
                    yf9Var2.l.clear();
                    yf9Var2.p();
                    break;
                }
                break;
            case 2:
                yf9 yf9Var3 = fg9Var.c;
                if (!yf9Var3.m.isEmpty()) {
                    yf9Var3.m.clear();
                    yf9Var3.p();
                    break;
                }
                break;
            case 3:
                fg9Var.c.t(xf9.a);
                break;
            case 4:
                fg9Var.c.t(xf9.b);
                break;
            default:
                fg9Var.c.t(xf9.c);
                break;
        }
    }
}
