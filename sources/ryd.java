// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ryd implements Runnable {
    public final a4e a;
    public final g2e b;

    public ryd(a4e a4eVar, g2e g2eVar) {
        this.a = a4eVar;
        this.b = g2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            g2e g2eVar = this.b;
            if (izd.h.f(this.a, this, a4e.h(g2eVar))) {
                a4e.j(this.a);
            }
        }
    }
}
