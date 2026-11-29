// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a71 implements hz5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d71 b;
    public final /* synthetic */ u61 c;

    public /* synthetic */ a71(d71 d71Var, u61 u61Var, byte b) {
        this.a = b;
        this.b = d71Var;
        this.c = u61Var;
    }

    @Override // hz5
    public final void a(int i) {
        byte b = this.a;
        u61 u61Var = this.c;
        d71 d71Var = this.b;
        switch (b) {
            case 0:
                u61Var.b = i;
                d71Var.getMessagesController().i4.h(d71Var.e, d71Var.d);
                hm.V3(d71Var.b);
                break;
            default:
                if (i == 4) {
                    d71Var.d.remove(u61Var);
                    d71Var.Z();
                } else {
                    u61Var.b = i;
                    hm.V3(d71Var.b);
                }
                d71Var.getMessagesController().i4.h(d71Var.e, d71Var.d);
                break;
        }
    }
}
