// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sab implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tab b;

    public /* synthetic */ sab(tab tabVar, byte b) {
        this.a = b;
        this.b = tabVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        tab tabVar = this.b;
        dpd dpdVar = (dpd) obj;
        switch (b) {
            case 0:
                tabVar.d(dpdVar);
                break;
            default:
                tabVar.b(dpdVar);
                break;
        }
    }
}
