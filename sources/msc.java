// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class msc implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ usc b;

    public /* synthetic */ msc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                uscVar.finishFragment();
                break;
            case 1:
                uscVar.J0();
                uscVar.finishFragment();
                break;
            case 2:
                uscVar.U = "";
                uscVar.M0(false);
                break;
            case 3:
                uscVar.p0();
                break;
            default:
                uscVar.w0();
                break;
        }
    }
}
