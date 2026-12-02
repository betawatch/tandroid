// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
