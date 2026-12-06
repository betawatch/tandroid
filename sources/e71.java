// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e71 implements w16 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h71 b;
    public final /* synthetic */ y61 c;

    public /* synthetic */ e71(h71 h71Var, y61 y61Var, byte b) {
        this.a = b;
        this.b = h71Var;
        this.c = y61Var;
    }

    @Override // w16
    public final void a(int i) {
        byte b = this.a;
        y61 y61Var = this.c;
        h71 h71Var = this.b;
        switch (b) {
            case 0:
                y61Var.b = i;
                h71Var.getMessagesController().k4.h(h71Var.e, h71Var.d);
                ul.X3(h71Var.b);
                break;
            default:
                if (i == 4) {
                    h71Var.d.remove(y61Var);
                    h71Var.Z();
                } else {
                    y61Var.b = i;
                    ul.X3(h71Var.b);
                }
                h71Var.getMessagesController().k4.h(h71Var.e, h71Var.d);
                break;
        }
    }
}
