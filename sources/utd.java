// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
