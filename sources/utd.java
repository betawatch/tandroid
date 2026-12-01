// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class utd implements Runnable {
    public final czd a;
    public final ixd b;

    public utd(czd czdVar, ixd ixdVar) {
        this.a = czdVar;
        this.b = ixdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            ixd ixdVar = this.b;
            if (lud.h.f(this.a, this, czd.h(ixdVar))) {
                czd.j(this.a);
            }
        }
    }
}
