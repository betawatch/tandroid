// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class t55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o14 b;
    public final /* synthetic */ int c;

    public /* synthetic */ t55(o14 o14Var, int i, byte b) {
        this.a = b;
        this.b = o14Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o14 o14Var = this.b;
        switch (b) {
            case 0:
                m27 m27Var = ((v55) ((lp3) o14Var.f).d).d;
                if (m27Var != null) {
                    m27Var.j(i);
                    break;
                }
                break;
            default:
                m27 m27Var2 = ((v55) ((lp3) o14Var.f).d).d;
                if (m27Var2 != null) {
                    m27Var2.k(i);
                    break;
                }
                break;
        }
    }
}
