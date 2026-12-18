// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l9e implements Runnable {
    public final tee a;
    public final zce b;

    public l9e(tee teeVar, zce zceVar) {
        this.a = teeVar;
        this.b = zceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            zce zceVar = this.b;
            if (cae.h.f(this.a, this, tee.h(zceVar))) {
                tee.j(this.a);
            }
        }
    }
}
