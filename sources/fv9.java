// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fv9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p77 b;

    public /* synthetic */ fv9(p77 p77Var, byte b) {
        this.a = b;
        this.b = p77Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                ((ox9) p77Var.b).i.post(new ex9(p77Var, exc, (byte) 0));
                break;
            default:
                ((ox9) p77Var.b).i.post(new ex9(p77Var, exc, (byte) 1));
                break;
        }
    }
}
