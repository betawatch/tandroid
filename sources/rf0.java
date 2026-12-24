// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rf0 implements vd1 {
    public final qf0[] a;

    public rf0(qf0[] qf0VarArr) {
        this.a = qf0VarArr;
    }

    @Override // vd1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qf0 qf0Var : this.a) {
            aw3 aw3Var = qf0Var.f;
            if (aw3Var == null) {
                q46.e("handle");
                throw null;
            }
            aw3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
