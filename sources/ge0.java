// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ge0 implements cc1 {
    public final fe0[] a;

    public ge0(fe0[] fe0VarArr) {
        this.a = fe0VarArr;
    }

    @Override // cc1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (fe0 fe0Var : this.a) {
            hs3 hs3Var = fe0Var.f;
            if (hs3Var == null) {
                ry5.e("handle");
                throw null;
            }
            hs3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
