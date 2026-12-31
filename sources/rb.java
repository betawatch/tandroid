// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new cf2(fcVar, (t8d) obj, (byte) 22));
                break;
            case 1:
                fcVar.e0.commission_permille = ((Integer) obj).intValue();
                fcVar.T0();
                break;
            default:
                fcVar.e0.duration_months = ((Integer) fcVar.g0.get(((Integer) obj).intValue())).intValue();
                fcVar.T0();
                break;
        }
    }
}
