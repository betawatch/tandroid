// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g64 extends i64 {
    public final xb1 c;
    public final /* synthetic */ k64 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g64(k64 k64Var, long j, xb1 xb1Var) {
        super(j);
        this.d = k64Var;
        this.c = xb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // i64
    public final String toString() {
        return super.toString() + this.c;
    }
}
