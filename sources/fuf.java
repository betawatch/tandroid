// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class fuf {
    public dce a(jhe jheVar) {
        return (dce) ice.d.getAndSet(jheVar, dce.d);
    }

    public lce b(jhe jheVar) {
        return (lce) ice.c.getAndSet(jheVar, lce.c);
    }

    public void c(lce lceVar, lce lceVar2) {
        ice.b.lazySet(lceVar, lceVar2);
    }

    public void d(lce lceVar, Thread thread) {
        ice.a.lazySet(lceVar, thread);
    }

    public boolean e(jhe jheVar, dce dceVar, dce dceVar2) {
        return huf.a(ice.d, jheVar, dceVar, dceVar2);
    }

    public boolean f(rce rceVar, Object obj, Object obj2) {
        return huf.a(ice.e, rceVar, obj, obj2);
    }

    public boolean g(rce rceVar, lce lceVar, lce lceVar2) {
        return huf.a(ice.c, rceVar, lceVar, lceVar2);
    }
}
