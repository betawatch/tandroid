// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ttd implements Runnable {
    public final bzd a;
    public final hxd b;

    public ttd(bzd bzdVar, hxd hxdVar) {
        this.a = bzdVar;
        this.b = hxdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            hxd hxdVar = this.b;
            if (kud.h.f(this.a, this, bzd.h(hxdVar))) {
                bzd.j(this.a);
            }
        }
    }
}
