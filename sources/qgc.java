// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qgc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgc b;

    public /* synthetic */ qgc(vgc vgcVar, byte b) {
        this.a = b;
        this.b = vgcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        vgc vgcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                vgcVar.dismiss();
                break;
            default:
                vgcVar.e2 = (String) obj;
                zoa zoaVar = vgcVar.l2;
                gl.r(zoaVar);
                gl.e3(zoaVar, 350L);
                break;
        }
    }
}
