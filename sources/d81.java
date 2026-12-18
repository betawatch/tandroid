// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d81 implements e96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g81 b;
    public final /* synthetic */ x71 c;

    public /* synthetic */ d81(g81 g81Var, x71 x71Var, byte b) {
        this.a = b;
        this.b = g81Var;
        this.c = x71Var;
    }

    @Override // e96
    public final void a(int i) {
        byte b = this.a;
        x71 x71Var = this.c;
        g81 g81Var = this.b;
        switch (b) {
            case 0:
                x71Var.b = i;
                g81Var.getMessagesController().n4.h(g81Var.e, g81Var.d);
                cm.Y3(g81Var.b);
                break;
            default:
                if (i == 4) {
                    g81Var.d.remove(x71Var);
                    g81Var.g0();
                } else {
                    x71Var.b = i;
                    cm.Y3(g81Var.b);
                }
                g81Var.getMessagesController().n4.h(g81Var.e, g81Var.d);
                break;
        }
    }
}
