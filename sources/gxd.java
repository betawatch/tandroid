// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gxd implements Runnable {
    public final p2e a;
    public final u0e b;

    public gxd(p2e p2eVar, u0e u0eVar) {
        this.a = p2eVar;
        this.b = u0eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            u0e u0eVar = this.b;
            if (xxd.h.f(this.a, this, p2e.h(u0eVar))) {
                p2e.j(this.a);
            }
        }
    }
}
