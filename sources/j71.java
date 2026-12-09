// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j71 implements b36 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m71 b;
    public final /* synthetic */ d71 c;

    public /* synthetic */ j71(m71 m71Var, d71 d71Var, byte b) {
        this.a = b;
        this.b = m71Var;
        this.c = d71Var;
    }

    @Override // b36
    public final void a(int i) {
        byte b = this.a;
        d71 d71Var = this.c;
        m71 m71Var = this.b;
        switch (b) {
            case 0:
                d71Var.b = i;
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                bm.Y3(m71Var.b);
                break;
            default:
                if (i == 4) {
                    m71Var.d.remove(d71Var);
                    m71Var.Z();
                } else {
                    d71Var.b = i;
                    bm.Y3(m71Var.b);
                }
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                break;
        }
    }
}
