// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class e94 implements gf6, cw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ e94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // cw2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        br8 br8Var = (br8) obj;
        switch (b) {
            case 1:
                br8Var.e(f);
                break;
            default:
                br8Var.R(f);
                break;
        }
    }

    @Override // gf6
    public final void invoke(Object obj) {
        ((oq8) obj).q(this.b);
    }
}
