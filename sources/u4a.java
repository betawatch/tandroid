// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u4a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp8 b;

    public /* synthetic */ u4a(zp8 zp8Var, byte b) {
        this.a = b;
        this.b = zp8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
                ((f7a) zp8Var.b).i.post(new u6a(zp8Var, exc, (byte) 0));
                break;
            default:
                ((f7a) zp8Var.b).i.post(new u6a(zp8Var, exc, (byte) 1));
                break;
        }
    }
}
