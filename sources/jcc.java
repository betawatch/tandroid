// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jcc implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ jcc(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.finishFragment();
                break;
            case 1:
                sccVar.F0();
                sccVar.finishFragment();
                break;
            case 2:
                sccVar.S = "";
                sccVar.I0(false);
                break;
            case 3:
                sccVar.n0();
                break;
            default:
                sccVar.t0();
                break;
        }
    }
}
