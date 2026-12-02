// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
