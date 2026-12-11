// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0b implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ c0b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.U1();
                break;
            case 1:
                hzc.P0(d3bVar.a, d3bVar.H0, d3bVar.getContext());
                break;
            default:
                d3bVar.U1();
                break;
        }
    }
}
