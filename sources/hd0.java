// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
            lq3 lq3Var = gd0Var.f;
            if (lq3Var == null) {
                vu5.e("handle");
                throw null;
            }
            lq3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
