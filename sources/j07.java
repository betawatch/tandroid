// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j07 extends b27 {
    public final String a;
    public final i07 b;

    public j07(String str, i07 i07Var) {
        this.a = str;
        this.b = i07Var;
    }

    @Override // b27
    public final void f(int i) {
        i07 i07Var;
        String str = this.a;
        if (str == null || (i07Var = this.b) == null) {
            return;
        }
        i07Var.q(i, str);
    }

    @Override // b27
    public final void i(int i) {
        i07 i07Var;
        String str = this.a;
        if (str == null || (i07Var = this.b) == null) {
            return;
        }
        i07Var.r(i, str);
    }
}
