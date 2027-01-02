// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c71 implements vy5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e71 b;
    public final /* synthetic */ w61 c;

    public /* synthetic */ c71(e71 e71Var, w61 w61Var, byte b) {
        this.a = b;
        this.b = e71Var;
        this.c = w61Var;
    }

    @Override // vy5
    public final void a(int i) {
        byte b = this.a;
        w61 w61Var = this.c;
        e71 e71Var = this.b;
        switch (b) {
            case 0:
                w61Var.b = i;
                e71Var.getMessagesController().n4.h(e71Var.e, e71Var.d);
                pm.a4(e71Var.b);
                break;
            default:
                if (i == 4) {
                    e71Var.d.remove(w61Var);
                    e71Var.e0();
                } else {
                    w61Var.b = i;
                    pm.a4(e71Var.b);
                }
                e71Var.getMessagesController().n4.h(e71Var.e, e71Var.d);
                break;
        }
    }
}
