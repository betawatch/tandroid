// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ae0 implements xb1 {
    public final zd0[] a;

    public ae0(zd0[] zd0VarArr) {
        this.a = zd0VarArr;
    }

    @Override // xb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (zd0 zd0Var : this.a) {
            lr3 lr3Var = zd0Var.f;
            if (lr3Var == null) {
                dw5.e("handle");
                throw null;
            }
            lr3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
