// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a4 implements Runnable {
    public final zh9 a;
    public final ib6 b;

    public a4(zh9 zh9Var, ib6 ib6Var) {
        this.a = zh9Var;
        this.b = ib6Var;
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
