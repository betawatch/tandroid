// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q92 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ q92(oa2 oa2Var, int i, byte b) {
        this.a = b;
        this.b = oa2Var;
        this.c = i;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.w0(i, (vx8) obj);
                break;
            default:
                oa2Var.w0(i, new ay8((String) obj));
                break;
        }
    }
}
