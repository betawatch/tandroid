// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
