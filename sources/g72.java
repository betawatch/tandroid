// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g72 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ g72(d82 d82Var, int i, byte b) {
        this.a = b;
        this.b = d82Var;
        this.c = i;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.h0(i, (lj8) obj);
                break;
            default:
                d82Var.h0(i, new qj8((String) obj));
                break;
        }
    }
}
