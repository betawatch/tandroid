// default package

import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                l21.u(fcVar.getParentActivity(), on6.M0((fcVar.c0 || fcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                fcVar.Z.g(fcVar.e0.end_date != 0 ? yja.f((r3 - fcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    cm.g3(fcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                TL_bots.updateStarRefProgram updatestarrefprogram = new TL_bots.updateStarRefProgram();
                updatestarrefprogram.bot = fcVar.getMessagesController().o1(fcVar.V);
                TL_payments.starRefProgram starrefprogram = fcVar.e0;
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
                ee eeVar = new ee(3, null, fcVar.getParentActivity());
                eeVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(updatestarrefprogram, new tb(fcVar, eeVar, b2));
                break;
        }
    }
}
