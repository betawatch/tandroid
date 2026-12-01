// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hd0 implements fb1 {
    public final gd0[] a;

    public hd0(gd0[] gd0VarArr) {
        this.a = gd0VarArr;
    }

    @Override // fb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (gd0 gd0Var : this.a) {
            kq3 kq3Var = gd0Var.f;
            if (kq3Var == null) {
                uu5.e("handle");
                throw null;
            }
            kq3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
