// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1b implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ q1b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.U1();
                break;
            case 1:
                i1d.P0(s4bVar.a, s4bVar.H0, s4bVar.getContext());
                break;
            default:
                s4bVar.U1();
                break;
        }
    }
}
