// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jrd implements Runnable {
    public final twd a;
    public final yud b;

    public jrd(twd twdVar, yud yudVar) {
        this.a = twdVar;
        this.b = yudVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            yud yudVar = this.b;
            if (asd.h.f(this.a, this, twd.h(yudVar))) {
                twd.j(this.a);
            }
        }
    }
}
