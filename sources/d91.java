// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d91 implements ma6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g91 b;
    public final /* synthetic */ x81 c;

    public /* synthetic */ d91(g91 g91Var, x81 x81Var, byte b) {
        this.a = b;
        this.b = g91Var;
        this.c = x81Var;
    }

    @Override // ma6
    public final void a(int i) {
        byte b = this.a;
        x81 x81Var = this.c;
        g91 g91Var = this.b;
        switch (b) {
            case 0:
                x81Var.b = i;
                g91Var.getMessagesController().n4.h(g91Var.e, g91Var.d);
                cn.Z3(g91Var.b);
                break;
            default:
                if (i == 4) {
                    g91Var.d.remove(x81Var);
                    g91Var.g0();
                } else {
                    x81Var.b = i;
                    cn.Z3(g91Var.b);
                }
                g91Var.getMessagesController().n4.h(g91Var.e, g91Var.d);
                break;
        }
    }
}
