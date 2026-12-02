// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rd6 extends sd6 implements c76 {
    public final f76 e;
    public final /* synthetic */ sn7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd6(sn7 sn7Var, f76 f76Var, aw7 aw7Var) {
        super(sn7Var, aw7Var);
        this.f = sn7Var;
        this.e = f76Var;
    }

    @Override // c76
    public final void b(f76 f76Var, v66 v66Var) {
        f76 f76Var2 = this.e;
        w66 w66Var = f76Var2.m().b;
        if (w66Var == w66.a) {
            this.f.h(this.a);
            return;
        }
        w66 w66Var2 = null;
        while (w66Var2 != w66Var) {
            a(e());
            w66Var2 = w66Var;
            w66Var = f76Var2.m().b;
        }
    }

    @Override // sd6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // sd6
    public final boolean d(f76 f76Var) {
        return this.e == f76Var;
    }

    @Override // sd6
    public final boolean e() {
        return this.e.m().b.compareTo(w66.d) >= 0;
    }
}
