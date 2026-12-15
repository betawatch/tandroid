// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dzd implements Runnable {
    public final m4e a;
    public final s2e b;

    public dzd(m4e m4eVar, s2e s2eVar) {
        this.a = m4eVar;
        this.b = s2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            s2e s2eVar = this.b;
            if (uzd.h.f(this.a, this, m4e.h(s2eVar))) {
                m4e.j(this.a);
            }
        }
    }
}
