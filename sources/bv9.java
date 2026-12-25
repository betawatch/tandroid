// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bv9 extends i86 {
    public final xd1 e;

    public bv9(xd1 xd1Var) {
        this.e = xd1Var;
    }

    @Override // i86
    public final boolean k() {
        return false;
    }

    @Override // i86
    public final void l(Throwable th) {
        this.e.resumeWith(etc.a);
    }
}
