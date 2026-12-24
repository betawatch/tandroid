// default package

import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tlgen.TLMethod_bots_updateStarRefProgram;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                s11.u(fcVar.getParentActivity(), wi6.M0((fcVar.Z || fcVar.b0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                fcVar.W.g(fcVar.b0.end_date != 0 ? aea.f((r3 - fcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (fcVar.b0.end_date != 0 && fcVar.e0) {
                    bm.h3(fcVar.Y, 1000L);
                    break;
                }
                break;
            default:
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().q1(fcVar.S);
                TL_payments.starRefProgram starrefprogram = fcVar.b0;
                tLMethod_bots_updateStarRefProgram.commission_permille = starrefprogram.commission_permille;
                int i = starrefprogram.duration_months;
                tLMethod_bots_updateStarRefProgram.duration_months = i;
                int i2 = tLMethod_bots_updateStarRefProgram.flags;
                if (i > 0) {
                    tLMethod_bots_updateStarRefProgram.flags = i2 | 1;
                    starrefprogram.duration_months = i | 1;
                } else {
                    tLMethod_bots_updateStarRefProgram.flags = i2 & (-2);
                    starrefprogram.duration_months = i & (-2);
                }
                de deVar = new de(3, null, fcVar.getParentActivity());
                deVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, deVar, b2));
                break;
        }
    }
}
