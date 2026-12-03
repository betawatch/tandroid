// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class k84 implements ac6, lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ k84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ul8 ul8Var = (ul8) obj;
        switch (b) {
            case 1:
                ul8Var.e(f);
                break;
            default:
                ul8Var.R(f);
                break;
        }
    }

    @Override // ac6
    public final void invoke(Object obj) {
        ((hl8) obj).q(this.b);
    }
}
