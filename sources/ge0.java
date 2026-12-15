// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
            bs3 bs3Var = fe0Var.f;
            if (bs3Var == null) {
                by5.e("handle");
                throw null;
            }
            bs3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
