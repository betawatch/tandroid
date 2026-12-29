// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h84 extends j84 {
    public final mc1 c;
    public final /* synthetic */ l84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h84(l84 l84Var, long j, mc1 mc1Var) {
        super(j);
        this.d = l84Var;
        this.c = mc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // j84
    public final String toString() {
        return super.toString() + this.c;
    }
}
