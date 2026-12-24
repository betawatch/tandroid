// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ace implements Runnable {
    public final jhe a;
    public final qfe b;

    public ace(jhe jheVar, qfe qfeVar) {
        this.a = jheVar;
        this.b = qfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            qfe qfeVar = this.b;
            if (rce.h.f(this.a, this, jhe.h(qfeVar))) {
                jhe.j(this.a);
            }
        }
    }
}
