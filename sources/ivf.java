// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ivf implements Runnable {
    public final p0g a;
    public final wyf b;

    public ivf(p0g p0gVar, wyf wyfVar) {
        this.a = p0gVar;
        this.b = wyfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            wyf wyfVar = this.b;
            if (zvf.h.f(this.a, this, p0g.h(wyfVar))) {
                p0g.j(this.a);
            }
        }
    }
}
