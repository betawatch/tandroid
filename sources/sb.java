// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ sb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                j4h.u(fcVar.getParentActivity(), rf6.M0((fcVar.c0 || fcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                fcVar.Z.g(fcVar.e0.end_date != 0 ? b7a.f((r3 - fcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    pm.i3(fcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                w1e w1eVar = new w1e();
                w1eVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                wxc wxcVar = fcVar.e0;
                w1eVar.commission_permille = wxcVar.commission_permille;
                int i = wxcVar.duration_months;
                w1eVar.duration_months = i;
                int i2 = w1eVar.flags;
                if (i > 0) {
                    w1eVar.flags = i2 | 1;
                    wxcVar.duration_months = i | 1;
                } else {
                    w1eVar.flags = i2 & (-2);
                    wxcVar.duration_months = i & (-2);
                }
                bf bfVar = new bf(3, null, fcVar.getParentActivity());
                bfVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(w1eVar, new tb(fcVar, bfVar, b2));
                break;
        }
    }
}
