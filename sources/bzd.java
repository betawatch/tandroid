// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bzd implements Runnable {
    public final k4e a;
    public final q2e b;

    public bzd(k4e k4eVar, q2e q2eVar) {
        this.a = k4eVar;
        this.b = q2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            q2e q2eVar = this.b;
            if (szd.h.f(this.a, this, k4e.h(q2eVar))) {
                k4e.j(this.a);
            }
        }
    }
}
