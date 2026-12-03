// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gdc implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;

    public /* synthetic */ gdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.finishFragment();
                break;
            case 1:
                pdcVar.G0();
                pdcVar.finishFragment();
                break;
            case 2:
                pdcVar.S = "";
                pdcVar.J0(false);
                break;
            case 3:
                pdcVar.o0();
                break;
            default:
                pdcVar.u0();
                break;
        }
    }
}
