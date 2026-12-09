// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fe0 implements cc1 {
    public final ee0[] a;

    public fe0(ee0[] ee0VarArr) {
        this.a = ee0VarArr;
    }

    @Override // cc1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ee0 ee0Var : this.a) {
            or3 or3Var = ee0Var.f;
            if (or3Var == null) {
                hx5.e("handle");
                throw null;
            }
            or3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
