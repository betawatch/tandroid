// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ de(byte b, vhc vhcVar, boolean[] zArr) {
        this.a = b;
        this.b = vhcVar;
        this.c = zArr;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                vhcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                break;
        }
    }
}
