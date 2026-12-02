// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
