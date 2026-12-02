// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class lbf {
    public xtd a(czd czdVar) {
        return (xtd) cud.d.getAndSet(czdVar, xtd.d);
    }

    public fud b(czd czdVar) {
        return (fud) cud.c.getAndSet(czdVar, fud.c);
    }

    public void c(fud fudVar, fud fudVar2) {
        cud.b.lazySet(fudVar, fudVar2);
    }

    public void d(fud fudVar, Thread thread) {
        cud.a.lazySet(fudVar, thread);
    }

    public boolean e(czd czdVar, xtd xtdVar, xtd xtdVar2) {
        return nbf.a(cud.d, czdVar, xtdVar, xtdVar2);
    }

    public boolean f(lud ludVar, Object obj, Object obj2) {
        return nbf.a(cud.e, ludVar, obj, obj2);
    }

    public boolean g(lud ludVar, fud fudVar, fud fudVar2) {
        return nbf.a(cud.c, ludVar, fudVar, fudVar2);
    }
}
