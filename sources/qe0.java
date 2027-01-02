// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qe0 implements nb1 {
    public final pe0[] a;

    public qe0(pe0[] pe0VarArr) {
        this.a = pe0VarArr;
    }

    @Override // nb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (pe0 pe0Var : this.a) {
            vp3 vp3Var = pe0Var.f;
            if (vp3Var == null) {
                mt5.e("handle");
                throw null;
            }
            vp3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
