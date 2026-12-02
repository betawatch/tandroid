// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
