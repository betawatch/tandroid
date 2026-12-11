// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mfc implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfc b;

    public /* synthetic */ mfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                tfcVar.finishFragment();
                break;
            case 1:
                tfcVar.C0();
                tfcVar.finishFragment();
                break;
            case 2:
                tfcVar.R = "";
                tfcVar.F0(false);
                break;
            case 3:
                tfcVar.j0();
                break;
            default:
                tfcVar.p0();
                break;
        }
    }
}
