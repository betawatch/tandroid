// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class p2e implements Runnable {
    public final w7e a;
    public final d6e b;

    public p2e(w7e w7eVar, d6e d6eVar) {
        this.a = w7eVar;
        this.b = d6eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            d6e d6eVar = this.b;
            if (g3e.h.f(this.a, this, w7e.h(d6eVar))) {
                w7e.j(this.a);
            }
        }
    }
}
