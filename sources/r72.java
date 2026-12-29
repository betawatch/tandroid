// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r72 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r72(p82 p82Var, int i, byte b) {
        this.a = b;
        this.b = p82Var;
        this.c = i;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.w0(i, (dr8) obj);
                break;
            default:
                p82Var.w0(i, new ir8((String) obj));
                break;
        }
    }
}
