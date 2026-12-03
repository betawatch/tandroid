// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s72 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s72(p82 p82Var, int i, byte b) {
        this.a = b;
        this.b = p82Var;
        this.c = i;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.v0(i, (fm8) obj);
                break;
            default:
                p82Var.v0(i, new km8((String) obj));
                break;
        }
    }
}
