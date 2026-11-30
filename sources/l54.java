// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l54 extends n54 {
    public final xa1 c;
    public final /* synthetic */ p54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l54(p54 p54Var, long j, xa1 xa1Var) {
        super(j);
        this.d = p54Var;
        this.c = xa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // n54
    public final String toString() {
        return super.toString() + this.c;
    }
}
