// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
