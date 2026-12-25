// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ac4 extends cc4 {
    public final xd1 c;
    public final /* synthetic */ ec4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac4(ec4 ec4Var, long j, xd1 xd1Var) {
        super(j);
        this.d = ec4Var;
        this.c = xd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // cc4
    public final String toString() {
        return super.toString() + this.c;
    }
}
