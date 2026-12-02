// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
