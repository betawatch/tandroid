// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f68 implements bz2 {
    public final /* synthetic */ yo1 a;

    public f68(yo1 yo1Var) {
        this.a = yo1Var;
    }

    @Override // bz2
    public final oz2 getContext() {
        return c54.a;
    }

    @Override // bz2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof il9;
        yo1 yo1Var = this.a;
        if (z) {
            yo1Var.a(null, ((il9) obj).a);
        } else {
            yo1Var.a(obj, null);
        }
    }
}
