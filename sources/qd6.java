// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qd6 {
    public final nd6 a;
    public final inc b = new inc(0.0f);
    public final inc c = new inc(0.0f);
    public final inc d = new inc(0.0f);
    public final inc e = new inc(0.0f);
    public final inc f = new inc(0.0f);
    public final inc g = new inc(0.0f);

    public qd6(rd6 rd6Var, nd6 nd6Var) {
        this.a = nd6Var;
    }

    public final void a(int i, boolean z) {
        inc incVar = this.c;
        inc incVar2 = this.b;
        if (z) {
            incVar2.c = i;
            incVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            incVar2.d(i);
            incVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
