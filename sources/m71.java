// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m71 implements a46 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p71 b;
    public final /* synthetic */ g71 c;

    public /* synthetic */ m71(p71 p71Var, g71 g71Var, byte b) {
        this.a = b;
        this.b = p71Var;
        this.c = g71Var;
    }

    @Override // a46
    public final void a(int i) {
        byte b = this.a;
        g71 g71Var = this.c;
        p71 p71Var = this.b;
        switch (b) {
            case 0:
                g71Var.b = i;
                p71Var.getMessagesController().k4.h(p71Var.e, p71Var.d);
                bm.Y3(p71Var.b);
                break;
            default:
                if (i == 4) {
                    p71Var.d.remove(g71Var);
                    p71Var.a0();
                } else {
                    g71Var.b = i;
                    bm.Y3(p71Var.b);
                }
                p71Var.getMessagesController().k4.h(p71Var.e, p71Var.d);
                break;
        }
    }
}
