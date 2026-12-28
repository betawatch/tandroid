// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dr2 extends fr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ hr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dr2(hr2 hr2Var, byte b) {
        super(hr2Var);
        this.f = b;
        this.h = hr2Var;
    }

    @Override // fr2
    public final Object a(int i) {
        byte b = this.f;
        hr2 hr2Var = this.h;
        switch (b) {
            case 0:
                return hr2Var.g(i);
            case 1:
                return new gr2(hr2Var, i);
            default:
                return hr2Var.l(i);
        }
    }
}
