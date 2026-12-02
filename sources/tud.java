// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
