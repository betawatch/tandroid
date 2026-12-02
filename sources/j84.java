// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
