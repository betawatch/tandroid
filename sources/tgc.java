// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tgc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ygc b;

    public /* synthetic */ tgc(ygc ygcVar, byte b) {
        this.a = b;
        this.b = ygcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ygc ygcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                ygcVar.dismiss();
                break;
            default:
                ygcVar.e2 = (String) obj;
                apa apaVar = ygcVar.l2;
                gl.r(apaVar);
                gl.e3(apaVar, 350L);
                break;
        }
    }
}
