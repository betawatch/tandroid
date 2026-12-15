// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class h94 implements ue6, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ h94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        lp8 lp8Var = (lp8) obj;
        switch (b) {
            case 1:
                lp8Var.c(f);
                break;
            default:
                lp8Var.R(f);
                break;
        }
    }

    @Override // ue6
    public final void invoke(Object obj) {
        ((yo8) obj).q(this.b);
    }
}
