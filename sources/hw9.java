// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u89 b;

    public /* synthetic */ hw9(u89 u89Var, byte b) {
        this.a = b;
        this.b = u89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        u89 u89Var = this.b;
        switch (b) {
            case 0:
                ((iy9) u89Var.b).i.post(new yx9(u89Var, exc, (byte) 0));
                break;
            default:
                ((iy9) u89Var.b).i.post(new yx9(u89Var, exc, (byte) 1));
                break;
        }
    }
}
