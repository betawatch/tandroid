// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bm9 extends x06 {
    public final y06 e;

    public bm9(y06 y06Var) {
        this.e = y06Var;
    }

    @Override // x06
    public final boolean k() {
        return false;
    }

    @Override // x06
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof xr2;
        y06 y06Var = this.e;
        if (z) {
            y06Var.resumeWith(w6f.a(((xr2) v).a));
        } else {
            y06Var.resumeWith(cod.a(v));
        }
    }
}
