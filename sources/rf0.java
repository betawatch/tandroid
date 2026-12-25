// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rf0 implements td1 {
    public final qf0[] a;

    public rf0(qf0[] qf0VarArr) {
        this.a = qf0VarArr;
    }

    @Override // td1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qf0 qf0Var : this.a) {
            yv3 yv3Var = qf0Var.f;
            if (yv3Var == null) {
                n46.e("handle");
                throw null;
            }
            yv3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
