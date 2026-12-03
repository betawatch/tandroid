// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
