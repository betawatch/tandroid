// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m18 b;
    public final /* synthetic */ ju9 c;

    public /* synthetic */ r08(m18 m18Var, ju9 ju9Var, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = ju9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju9 ju9Var = this.c;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.C0(ju9Var, true);
                break;
            default:
                m18Var.B0(ju9Var);
                break;
        }
    }
}
