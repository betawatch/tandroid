// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g08 implements m39 {
    public static final ms7 c = new ms7(8);
    public static final ms2 d = new ms2(6);
    public qf3 a;
    public volatile m39 b;

    public g08(ms7 ms7Var, m39 m39Var) {
        this.a = ms7Var;
        this.b = m39Var;
    }

    public final void a(qf3 qf3Var) {
        m39 m39Var;
        m39 m39Var2;
        m39 m39Var3 = this.b;
        ms2 ms2Var = d;
        if (m39Var3 != ms2Var) {
            qf3Var.h(m39Var3);
            return;
        }
        synchronized (this) {
            m39Var = this.b;
            if (m39Var != ms2Var) {
                m39Var2 = m39Var;
            } else {
                this.a = new cr6(this.a, qf3Var, (byte) 11);
                m39Var2 = null;
            }
        }
        if (m39Var2 != null) {
            qf3Var.h(m39Var);
        }
    }

    @Override // m39
    public final Object get() {
        return this.b.get();
    }
}
