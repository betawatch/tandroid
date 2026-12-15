// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r1b implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ r1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.U1();
                break;
            case 1:
                k1d.P0(t4bVar.a, t4bVar.H0, t4bVar.getContext());
                break;
            default:
                t4bVar.U1();
                break;
        }
    }
}
