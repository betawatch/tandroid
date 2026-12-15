// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ge0 implements fc1 {
    public final fe0[] a;

    public ge0(fe0[] fe0VarArr) {
        this.a = fe0VarArr;
    }

    @Override // fc1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (fe0 fe0Var : this.a) {
            es3 es3Var = fe0Var.f;
            if (es3Var == null) {
                ey5.e("handle");
                throw null;
            }
            es3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
