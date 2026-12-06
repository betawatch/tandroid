// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class n08 implements v39 {
    public static final ts7 c = new ts7(8);
    public static final qs2 d = new qs2(6);
    public wf3 a;
    public volatile v39 b;

    public n08(ts7 ts7Var, v39 v39Var) {
        this.a = ts7Var;
        this.b = v39Var;
    }

    public final void a(wf3 wf3Var) {
        v39 v39Var;
        v39 v39Var2;
        v39 v39Var3 = this.b;
        qs2 qs2Var = d;
        if (v39Var3 != qs2Var) {
            wf3Var.g(v39Var3);
            return;
        }
        synchronized (this) {
            v39Var = this.b;
            if (v39Var != qs2Var) {
                v39Var2 = v39Var;
            } else {
                this.a = new ir6(this.a, wf3Var, (byte) 11);
                v39Var2 = null;
            }
        }
        if (v39Var2 != null) {
            wf3Var.g(v39Var);
        }
    }

    @Override // v39
    public final Object get() {
        return this.b.get();
    }
}
