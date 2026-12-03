// default package

import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc b;

    public /* synthetic */ pb(cc ccVar, byte b) {
        this.a = b;
        this.b = ccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        cc ccVar = this.b;
        switch (b) {
            case 0:
                k11.u(ccVar.getParentActivity(), of6.M0((ccVar.Z || ccVar.b0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                ccVar.W.g(ccVar.b0.end_date != 0 ? o8a.f((r3 - ccVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (ccVar.b0.end_date != 0 && ccVar.e0) {
                    ol.e3(ccVar.Y, 1000L);
                    break;
                }
                break;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().o1(ccVar.S);
                TL_payments.starRefProgram starrefprogram = ccVar.b0;
                updatestarrefprogram.commission_permille = starrefprogram.commission_permille;
                int i = starrefprogram.duration_months;
                updatestarrefprogram.duration_months = i;
                int i2 = updatestarrefprogram.flags;
                if (i > 0) {
                    updatestarrefprogram.flags = i2 | 1;
                    starrefprogram.duration_months = i | 1;
                } else {
                    updatestarrefprogram.flags = i2 & (-2);
                    starrefprogram.duration_months = i & (-2);
                }
                pd pdVar = new pd(3, null, ccVar.getParentActivity());
                pdVar.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, pdVar, b2));
                break;
        }
    }
}
