// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a4 implements Runnable {
    public final ee9 a;
    public final f96 b;

    public a4(ee9 ee9Var, f96 f96Var) {
        this.a = ee9Var;
        this.b = f96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            if (d4.f.b(this.a, this, d4.h(this.b))) {
                d4.e(this.a);
            }
        }
    }
}
