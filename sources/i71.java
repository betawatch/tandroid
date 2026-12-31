// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i71 implements x06 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k71 b;
    public final /* synthetic */ c71 c;

    public /* synthetic */ i71(k71 k71Var, c71 c71Var, byte b) {
        this.a = b;
        this.b = k71Var;
        this.c = c71Var;
    }

    @Override // x06
    public final void a(int i) {
        byte b = this.a;
        c71 c71Var = this.c;
        k71 k71Var = this.b;
        switch (b) {
            case 0:
                c71Var.b = i;
                k71Var.getMessagesController().n4.h(k71Var.e, k71Var.d);
                pm.a4(k71Var.b);
                break;
            default:
                if (i == 4) {
                    k71Var.d.remove(c71Var);
                    k71Var.e0();
                } else {
                    c71Var.b = i;
                    pm.a4(k71Var.b);
                }
                k71Var.getMessagesController().n4.h(k71Var.e, k71Var.d);
                break;
        }
    }
}
