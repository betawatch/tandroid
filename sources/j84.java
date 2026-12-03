// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class j84 implements zb6, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ j84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // kv2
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

    @Override // zb6
    public final void invoke(Object obj) {
        ((hl8) obj).q(this.b);
    }
}
