// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class c74 extends e74 {
    public final wb1 c;
    public final /* synthetic */ g74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c74(g74 g74Var, long j, wb1 wb1Var) {
        super(j);
        this.d = g74Var;
        this.c = wb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // e74
    public final String toString() {
        return super.toString() + this.c;
    }
}
