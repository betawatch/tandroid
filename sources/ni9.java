// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi9 b;

    public /* synthetic */ ni9(oi9 oi9Var, byte b) {
        this.a = b;
        this.b = oi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oi9 oi9Var = this.b;
        switch (b) {
            case 0:
                qi9 qi9Var = oi9Var.b.d;
                if (qi9Var != null) {
                    qi9Var.postRunnable(qi9Var.x);
                    break;
                }
                break;
            case 1:
                qi9 qi9Var2 = oi9Var.b.d;
                if (qi9Var2 != null) {
                    qi9Var2.postRunnable(qi9Var2.x);
                    break;
                }
                break;
            default:
                si9 si9Var = oi9Var.b;
                qi9 qi9Var3 = si9Var.d;
                qi9Var3.getClass();
                qi9Var3.postRunnable(new pi9(qi9Var3, (byte) 1));
                si9Var.d = null;
                break;
        }
    }
}
