// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fn9 extends t16 {
    public final u16 e;

    public fn9(u16 u16Var) {
        this.e = u16Var;
    }

    @Override // t16
    public final boolean k() {
        return false;
    }

    @Override // t16
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        u16 u16Var = this.e;
        if (z) {
            u16Var.resumeWith(q8f.a(((js2) v).a));
        } else {
            u16Var.resumeWith(upd.a(v));
        }
    }
}
