// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class i74 extends k74 {
    public final gc1 c;
    public final /* synthetic */ m74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i74(m74 m74Var, long j, gc1 gc1Var) {
        super(j);
        this.d = m74Var;
        this.c = gc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // k74
    public final String toString() {
        return super.toString() + this.c;
    }
}
