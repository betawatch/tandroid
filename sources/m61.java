// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m61 implements m06 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p61 b;
    public final /* synthetic */ g61 c;

    public /* synthetic */ m61(p61 p61Var, g61 g61Var, byte b) {
        this.a = b;
        this.b = p61Var;
        this.c = g61Var;
    }

    @Override // m06
    public final void a(int i) {
        byte b = this.a;
        g61 g61Var = this.c;
        p61 p61Var = this.b;
        switch (b) {
            case 0:
                g61Var.b = i;
                p61Var.getMessagesController().i4.h(p61Var.e, p61Var.d);
                gl.W3(p61Var.b);
                break;
            default:
                if (i == 4) {
                    p61Var.d.remove(g61Var);
                    p61Var.Z();
                } else {
                    g61Var.b = i;
                    gl.W3(p61Var.b);
                }
                p61Var.getMessagesController().i4.h(p61Var.e, p61Var.d);
                break;
        }
    }
}
