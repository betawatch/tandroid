// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cbg {
    public final mbg a;
    public wr5[] b;

    public cbg() {
        this(new mbg());
    }

    public final void a() {
        wr5[] wr5VarArr = this.b;
        if (wr5VarArr != null) {
            wr5 wr5Var = wr5VarArr[0];
            wr5 wr5Var2 = wr5VarArr[1];
            mbg mbgVar = this.a;
            if (wr5Var2 == null) {
                wr5Var2 = mbgVar.a.f(2);
            }
            if (wr5Var == null) {
                wr5Var = mbgVar.a.f(1);
            }
            h(wr5.a(wr5Var, wr5Var2));
            wr5 wr5Var3 = this.b[tfi.a(16)];
            if (wr5Var3 != null) {
                g(wr5Var3);
            }
            wr5 wr5Var4 = this.b[tfi.a(32)];
            if (wr5Var4 != null) {
                e(wr5Var4);
            }
            wr5 wr5Var5 = this.b[tfi.a(64)];
            if (wr5Var5 != null) {
                i(wr5Var5);
            }
        }
    }

    public abstract mbg b();

    public void c(int i, wr5 wr5Var) {
        if (this.b == null) {
            this.b = new wr5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[tfi.a(i2)] = wr5Var;
            }
        }
    }

    public void d(int i, wr5 wr5Var) {
        if (i != 8) {
            return;
        }
        ld6.l("Ignoring visibility inset not available for IME");
    }

    public abstract void f(wr5 wr5Var);

    public abstract void h(wr5 wr5Var);

    public cbg(mbg mbgVar) {
        this.a = mbgVar;
    }

    public void e(wr5 wr5Var) {
    }

    public void g(wr5 wr5Var) {
    }

    public void i(wr5 wr5Var) {
    }

    public void j(int i, boolean z) {
    }
}
