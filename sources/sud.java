// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sud implements Runnable {
    public final b0e a;
    public final hyd b;

    public sud(b0e b0eVar, hyd hydVar) {
        this.a = b0eVar;
        this.b = hydVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            hyd hydVar = this.b;
            if (jvd.h.f(this.a, this, b0e.h(hydVar))) {
                b0e.j(this.a);
            }
        }
    }
}
