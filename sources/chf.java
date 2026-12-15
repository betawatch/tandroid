// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class chf {
    public izd a(o4e o4eVar) {
        return (izd) nzd.d.getAndSet(o4eVar, izd.d);
    }

    public qzd b(o4e o4eVar) {
        return (qzd) nzd.c.getAndSet(o4eVar, qzd.c);
    }

    public void c(qzd qzdVar, qzd qzdVar2) {
        nzd.b.lazySet(qzdVar, qzdVar2);
    }

    public void d(qzd qzdVar, Thread thread) {
        nzd.a.lazySet(qzdVar, thread);
    }

    public boolean e(o4e o4eVar, izd izdVar, izd izdVar2) {
        return dhf.a(nzd.d, o4eVar, izdVar, izdVar2);
    }

    public boolean f(wzd wzdVar, Object obj, Object obj2) {
        return dhf.a(nzd.e, wzdVar, obj, obj2);
    }

    public boolean g(wzd wzdVar, qzd qzdVar, qzd qzdVar2) {
        return dhf.a(nzd.c, wzdVar, qzdVar, qzdVar2);
    }
}
