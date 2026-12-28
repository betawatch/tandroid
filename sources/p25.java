// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p25 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s25 b;

    public /* synthetic */ p25(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.b(f / 1000.0f);
                break;
            default:
                s25Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
