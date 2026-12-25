// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b91 implements ja6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e91 b;
    public final /* synthetic */ v81 c;

    public /* synthetic */ b91(e91 e91Var, v81 v81Var, byte b) {
        this.a = b;
        this.b = e91Var;
        this.c = v81Var;
    }

    @Override // ja6
    public final void a(int i) {
        byte b = this.a;
        v81 v81Var = this.c;
        e91 e91Var = this.b;
        switch (b) {
            case 0:
                v81Var.b = i;
                e91Var.getMessagesController().n4.h(e91Var.e, e91Var.d);
                cn.Z3(e91Var.b);
                break;
            default:
                if (i == 4) {
                    e91Var.d.remove(v81Var);
                    e91Var.g0();
                } else {
                    v81Var.b = i;
                    cn.Z3(e91Var.b);
                }
                e91Var.getMessagesController().n4.h(e91Var.e, e91Var.d);
                break;
        }
    }
}
