// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class r55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m14 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r55(m14 m14Var, int i, byte b) {
        this.a = b;
        this.b = m14Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        m14 m14Var = this.b;
        switch (b) {
            case 0:
                j27 j27Var = ((t55) ((jp3) m14Var.f).d).d;
                if (j27Var != null) {
                    j27Var.j(i);
                    break;
                }
                break;
            default:
                j27 j27Var2 = ((t55) ((jp3) m14Var.f).d).d;
                if (j27Var2 != null) {
                    j27Var2.k(i);
                    break;
                }
                break;
        }
    }
}
