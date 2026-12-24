// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s72 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s72(q82 q82Var, int i, byte b) {
        this.a = b;
        this.b = q82Var;
        this.c = i;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        q82 q82Var = this.b;
        switch (b) {
            case 0:
                q82Var.w0(i, (mr8) obj);
                break;
            default:
                q82Var.w0(i, new rr8((String) obj));
                break;
        }
    }
}
