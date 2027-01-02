// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                i4h.u(fcVar.getParentActivity(), md6.M0((fcVar.c0 || fcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                fcVar.Z.g(fcVar.e0.end_date != 0 ? p2a.f((r3 - fcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    pm.i3(fcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                b2e b2eVar = new b2e();
                b2eVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                zxc zxcVar = fcVar.e0;
                b2eVar.commission_permille = zxcVar.commission_permille;
                int i = zxcVar.duration_months;
                b2eVar.duration_months = i;
                int i2 = b2eVar.flags;
                if (i > 0) {
                    b2eVar.flags = i2 | 1;
                    zxcVar.duration_months = i | 1;
                } else {
                    b2eVar.flags = i2 & (-2);
                    zxcVar.duration_months = i & (-2);
                }
                bf bfVar = new bf(3, null, fcVar.getParentActivity());
                bfVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(b2eVar, new tb(fcVar, bfVar, b2));
                break;
        }
    }
}
