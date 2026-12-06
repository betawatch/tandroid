// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f74 extends h74 {
    public final bc1 c;
    public final /* synthetic */ j74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f74(j74 j74Var, long j, bc1 bc1Var) {
        super(j);
        this.d = j74Var;
        this.c = bc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // h74
    public final String toString() {
        return super.toString() + this.c;
    }
}
