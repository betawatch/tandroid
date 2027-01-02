// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i2 implements Runnable {
    public final o2 a;
    public final f96 b;

    public i2(o2 o2Var, f96 f96Var) {
        this.a = o2Var;
        this.b = f96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            Object k = o2.k(this.b);
            if (u2.h.b(this.a, this, k)) {
                o2.h(this.a, false);
            }
        }
    }
}
