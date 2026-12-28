// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q72 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ q72(o82 o82Var, int i, byte b) {
        this.a = b;
        this.b = o82Var;
        this.c = i;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.w0(i, (lp8) obj);
                break;
            default:
                o82Var.w0(i, new qp8((String) obj));
                break;
        }
    }
}
