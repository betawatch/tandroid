// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class m8f {
    public ard a(gwd gwdVar) {
        return (ard) frd.d.getAndSet(gwdVar, ard.d);
    }

    public ird b(gwd gwdVar) {
        return (ird) frd.c.getAndSet(gwdVar, ird.c);
    }

    public void c(ird irdVar, ird irdVar2) {
        frd.b.lazySet(irdVar, irdVar2);
    }

    public void d(ird irdVar, Thread thread) {
        frd.a.lazySet(irdVar, thread);
    }

    public boolean e(gwd gwdVar, ard ardVar, ard ardVar2) {
        return o8f.a(frd.d, gwdVar, ardVar, ardVar2);
    }

    public boolean f(ord ordVar, Object obj, Object obj2) {
        return o8f.a(frd.e, ordVar, obj, obj2);
    }

    public boolean g(ord ordVar, ird irdVar, ird irdVar2) {
        return o8f.a(frd.c, ordVar, irdVar, irdVar2);
    }
}
