// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cc4 extends ec4 {
    public final zd1 c;
    public final /* synthetic */ gc4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc4(gc4 gc4Var, long j, zd1 zd1Var) {
        super(j);
        this.d = gc4Var;
        this.c = zd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // ec4
    public final String toString() {
        return super.toString() + this.c;
    }
}
