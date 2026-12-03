// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ud0 implements rb1 {
    public final td0[] a;

    public ud0(td0[] td0VarArr) {
        this.a = td0VarArr;
    }

    @Override // rb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (td0 td0Var : this.a) {
            fr3 fr3Var = td0Var.f;
            if (fr3Var == null) {
                ov5.e("handle");
                throw null;
            }
            fr3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
