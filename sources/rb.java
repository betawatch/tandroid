// default package

import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec b;

    public /* synthetic */ rb(ec ecVar, byte b) {
        this.a = b;
        this.b = ecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ec ecVar = this.b;
        switch (b) {
            case 0:
                v11.u(ecVar.getParentActivity(), jh6.M0((ecVar.Z || ecVar.b0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                ecVar.W.g(ecVar.b0.end_date != 0 ? vaa.f((r3 - ecVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (ecVar.b0.end_date != 0 && ecVar.e0) {
                    am.g3(ecVar.Y, 1000L);
                    break;
                }
                break;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = ecVar.getMessagesController().o1(ecVar.S);
                TL_payments.starRefProgram starrefprogram = ecVar.b0;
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
                ce ceVar = new ce(3, null, ecVar.getParentActivity());
                ceVar.r(150L);
                ecVar.getConnectionsManager().sendRequest(updatestarrefprogram, new sb(ecVar, ceVar, b2));
                break;
        }
    }
}
