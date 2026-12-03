// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ts1 extends e07 {
    public final /* synthetic */ bw1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(bw1 bw1Var, wr1 wr1Var, zr1 zr1Var) {
        super(wr1Var, zr1Var);
        this.x = bw1Var;
    }

    @Override // e07
    public final void p(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
