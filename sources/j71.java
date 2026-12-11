// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j71 implements z26 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m71 b;
    public final /* synthetic */ d71 c;

    public /* synthetic */ j71(m71 m71Var, d71 d71Var, byte b) {
        this.a = b;
        this.b = m71Var;
        this.c = d71Var;
    }

    @Override // z26
    public final void a(int i) {
        byte b = this.a;
        d71 d71Var = this.c;
        m71 m71Var = this.b;
        switch (b) {
            case 0:
                d71Var.b = i;
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                am.Y3(m71Var.b);
                break;
            default:
                if (i == 4) {
                    m71Var.d.remove(d71Var);
                    m71Var.a0();
                } else {
                    d71Var.b = i;
                    am.Y3(m71Var.b);
                }
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                break;
        }
    }
}
