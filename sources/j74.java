// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j74 extends l74 {
    public final gc1 c;
    public final /* synthetic */ n74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j74(n74 n74Var, long j, gc1 gc1Var) {
        super(j);
        this.d = n74Var;
        this.c = gc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // l74
    public final String toString() {
        return super.toString() + this.c;
    }
}
