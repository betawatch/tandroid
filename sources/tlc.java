// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tlc implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ylc b;

    public /* synthetic */ tlc(ylc ylcVar, byte b) {
        this.a = b;
        this.b = ylcVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        ylc ylcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ylcVar.dismiss();
                break;
            default:
                ylcVar.e2 = (String) obj;
                aua auaVar = ylcVar.l2;
                bm.r(auaVar);
                bm.g3(auaVar, 350L);
                break;
        }
    }
}
