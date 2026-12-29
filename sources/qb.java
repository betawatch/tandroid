// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                f21.u(dcVar.getParentActivity(), fj6.M0((dcVar.c0 || dcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                dcVar.Z.g(dcVar.e0.end_date != 0 ? bda.f((r3 - dcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (dcVar.e0.end_date != 0 && dcVar.h0) {
                    nm.i3(dcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                usd usdVar = new usd();
                usdVar.bot = dcVar.getMessagesController().s1(dcVar.V);
                ctc ctcVar = dcVar.e0;
                usdVar.commission_permille = ctcVar.commission_permille;
                int i = ctcVar.duration_months;
                usdVar.duration_months = i;
                int i2 = usdVar.flags;
                if (i > 0) {
                    usdVar.flags = i2 | 1;
                    ctcVar.duration_months = i | 1;
                } else {
                    usdVar.flags = i2 & (-2);
                    ctcVar.duration_months = i & (-2);
                }
                ze zeVar = new ze(3, null, dcVar.getParentActivity());
                zeVar.r(150L);
                dcVar.getConnectionsManager().sendRequest(usdVar, new rb(dcVar, zeVar, b2));
                break;
        }
    }
}
