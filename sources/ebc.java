// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ebc implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;

    public /* synthetic */ ebc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.finishFragment();
                break;
            case 1:
                nbcVar.F0();
                nbcVar.finishFragment();
                break;
            case 2:
                nbcVar.S = "";
                nbcVar.I0(false);
                break;
            case 3:
                nbcVar.n0();
                break;
            default:
                nbcVar.t0();
                break;
        }
    }
}
