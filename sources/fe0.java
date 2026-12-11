// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
            nr3 nr3Var = ee0Var.f;
            if (nr3Var == null) {
                fx5.e("handle");
                throw null;
            }
            nr3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
