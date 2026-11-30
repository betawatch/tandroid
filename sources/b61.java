// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b61 implements pz5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ v51 c;

    public /* synthetic */ b61(e61 e61Var, v51 v51Var, byte b) {
        this.a = b;
        this.b = e61Var;
        this.c = v51Var;
    }

    @Override // pz5
    public final void a(int i) {
        byte b = this.a;
        v51 v51Var = this.c;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                v51Var.b = i;
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                hl.W3(e61Var.b);
                break;
            default:
                if (i == 4) {
                    e61Var.d.remove(v51Var);
                    e61Var.Y();
                } else {
                    v51Var.b = i;
                    hl.W3(e61Var.b);
                }
                e61Var.getMessagesController().i4.h(e61Var.e, e61Var.d);
                break;
        }
    }
}
