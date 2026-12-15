// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fzd implements Runnable {
    public final o4e a;
    public final u2e b;

    public fzd(o4e o4eVar, u2e u2eVar) {
        this.a = o4eVar;
        this.b = u2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            u2e u2eVar = this.b;
            if (wzd.h.f(this.a, this, o4e.h(u2eVar))) {
                o4e.j(this.a);
            }
        }
    }
}
