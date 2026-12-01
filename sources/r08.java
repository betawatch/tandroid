// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
