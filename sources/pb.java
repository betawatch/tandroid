// default package

import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                m11.u(ccVar.getParentActivity(), nd6.M0((ccVar.Z || ccVar.b0.end_date != 0) ? 2131754307 : 2131754320, null));
                break;
            case 1:
                ccVar.W.g(ccVar.b0.end_date != 0 ? w5a.f((r3 - ccVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (ccVar.b0.end_date != 0 && ccVar.e0) {
                    hm.d3(ccVar.Y, 1000L);
                    break;
                }
                break;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ccVar.getMessagesController().p1(ccVar.S);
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
                ie ieVar = new ie(3, null, ccVar.getParentActivity());
                ieVar.q(150L);
                ccVar.getConnectionsManager().sendRequest(updatestarrefprogram, new qb(ccVar, ieVar, b2));
                break;
        }
    }
}
