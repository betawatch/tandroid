// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m51 b;

    public /* synthetic */ f51(m51 m51Var, byte b) {
        this.a = b;
        this.b = m51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m51 m51Var = this.b;
        switch (b) {
            case 0:
                m51Var.j0();
                break;
            case 1:
                m51Var.n0();
                break;
            default:
                f51 f51Var = m51Var.e;
                bm.r(f51Var);
                bm.h3(f51Var, 5000L);
                break;
        }
    }
}
