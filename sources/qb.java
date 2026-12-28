// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc b;

    public /* synthetic */ qb(dc dcVar, byte b) {
        this.a = b;
        this.b = dcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        dc dcVar = this.b;
        switch (b) {
            case 0:
                e21.u(dcVar.getParentActivity(), ki6.M0((dcVar.c0 || dcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                dcVar.Z.g(dcVar.e0.end_date != 0 ? hba.f((r3 - dcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (dcVar.e0.end_date != 0 && dcVar.h0) {
                    nm.i3(dcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                zpd zpdVar = new zpd();
                zpdVar.bot = dcVar.getMessagesController().s1(dcVar.V);
                kqc kqcVar = dcVar.e0;
                zpdVar.commission_permille = kqcVar.commission_permille;
                int i = kqcVar.duration_months;
                zpdVar.duration_months = i;
                int i2 = zpdVar.flags;
                if (i > 0) {
                    zpdVar.flags = i2 | 1;
                    kqcVar.duration_months = i | 1;
                } else {
                    zpdVar.flags = i2 & (-2);
                    kqcVar.duration_months = i & (-2);
                }
                ze zeVar = new ze(3, null, dcVar.getParentActivity());
                zeVar.r(150L);
                dcVar.getConnectionsManager().sendRequest(zpdVar, new rb(dcVar, zeVar, b2));
                break;
        }
    }
}
