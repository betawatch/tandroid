// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tud implements Runnable {
    public final c0e a;
    public final iyd b;

    public tud(c0e c0eVar, iyd iydVar) {
        this.a = c0eVar;
        this.b = iydVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            iyd iydVar = this.b;
            if (kvd.h.f(this.a, this, c0e.h(iydVar))) {
                c0e.j(this.a);
            }
        }
    }
}
