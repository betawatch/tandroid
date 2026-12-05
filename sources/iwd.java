// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class iwd implements Runnable {
    public final r1e a;
    public final xzd b;

    public iwd(r1e r1eVar, xzd xzdVar) {
        this.a = r1eVar;
        this.b = xzdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            xzd xzdVar = this.b;
            if (zwd.h.f(this.a, this, r1e.h(xzdVar))) {
                r1e.j(this.a);
            }
        }
    }
}
