// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nwd implements Runnable {
    public final w1e a;
    public final b0e b;

    public nwd(w1e w1eVar, b0e b0eVar) {
        this.a = w1eVar;
        this.b = b0eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            b0e b0eVar = this.b;
            if (exd.h.f(this.a, this, w1e.h(b0eVar))) {
                w1e.j(this.a);
            }
        }
    }
}
