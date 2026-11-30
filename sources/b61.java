// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b61 implements my5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ v51 c;

    public /* synthetic */ b61(e61 e61Var, v51 v51Var, byte b) {
        this.a = b;
        this.b = e61Var;
        this.c = v51Var;
    }

    @Override // my5
    public final void a(int i) {
        byte b = this.a;
        v51 v51Var = this.c;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                v51Var.b = i;
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                gl.W3(e61Var.b);
                break;
            default:
                if (i == 4) {
                    e61Var.d.remove(v51Var);
                    e61Var.X();
                } else {
                    v51Var.b = i;
                    gl.W3(e61Var.b);
                }
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                break;
        }
    }
}
