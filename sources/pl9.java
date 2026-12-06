// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pl9 extends vz5 {
    public final wz5 e;

    public pl9(wz5 wz5Var) {
        this.e = wz5Var;
    }

    @Override // vz5
    public final boolean k() {
        return false;
    }

    @Override // vz5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof tr2;
        wz5 wz5Var = this.e;
        if (z) {
            wz5Var.resumeWith(i6f.a(((tr2) v).a));
        } else {
            wz5Var.resumeWith(qnd.a(v));
        }
    }
}
