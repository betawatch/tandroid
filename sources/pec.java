// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pec implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uec b;

    public /* synthetic */ pec(uec uecVar, byte b) {
        this.a = b;
        this.b = uecVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        uec uecVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                uecVar.dismiss();
                break;
            default:
                uecVar.i2 = (String) obj;
                mpa mpaVar = uecVar.p2;
                hm.r(mpaVar);
                hm.d3(mpaVar, 350L);
                break;
        }
    }
}
