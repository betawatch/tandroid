// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u71 implements i46 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w71 b;
    public final /* synthetic */ o71 c;

    public /* synthetic */ u71(w71 w71Var, o71 o71Var, byte b) {
        this.a = b;
        this.b = w71Var;
        this.c = o71Var;
    }

    @Override // i46
    public final void a(int i) {
        byte b = this.a;
        o71 o71Var = this.c;
        w71 w71Var = this.b;
        switch (b) {
            case 0:
                o71Var.b = i;
                w71Var.getMessagesController().n4.h(w71Var.e, w71Var.d);
                nm.a4(w71Var.b);
                break;
            default:
                if (i == 4) {
                    w71Var.d.remove(o71Var);
                    w71Var.h0();
                } else {
                    o71Var.b = i;
                    nm.a4(w71Var.b);
                }
                w71Var.getMessagesController().n4.h(w71Var.e, w71Var.d);
                break;
        }
    }
}
