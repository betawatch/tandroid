// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mx7 implements oy8 {
    public static final ig7 c = new ig7(13);
    public static final gq2 d = new gq2(6);
    public he3 a;
    public volatile oy8 b;

    public mx7(ig7 ig7Var, oy8 oy8Var) {
        this.a = ig7Var;
        this.b = oy8Var;
    }

    public final void a(he3 he3Var) {
        oy8 oy8Var;
        oy8 oy8Var2;
        oy8 oy8Var3 = this.b;
        gq2 gq2Var = d;
        if (oy8Var3 != gq2Var) {
            he3Var.i(oy8Var3);
            return;
        }
        synchronized (this) {
            oy8Var = this.b;
            if (oy8Var != gq2Var) {
                oy8Var2 = oy8Var;
            } else {
                this.a = new fi6(this.a, he3Var, (byte) 16);
                oy8Var2 = null;
            }
        }
        if (oy8Var2 != null) {
            he3Var.i(oy8Var);
        }
    }

    @Override // oy8
    public final Object get() {
        return this.b.get();
    }
}
