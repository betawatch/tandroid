// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rd4(zd4 zd4Var, int i, byte b) {
        this.a = b;
        this.b = zd4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zd4 zd4Var = this.b;
        switch (b) {
            case 0:
                ne4 ne4Var = zd4Var.g0;
                if (ne4Var != null) {
                    ne4Var.b(zd4Var, i);
                }
                zd4Var.g();
                break;
            case 1:
                zd4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                zd4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                zd4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
