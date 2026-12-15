// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n1b implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ n1b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.U1();
                break;
            case 1:
                z0d.P0(p4bVar.a, p4bVar.H0, p4bVar.getContext());
                break;
            default:
                p4bVar.U1();
                break;
        }
    }
}
