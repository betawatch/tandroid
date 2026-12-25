// default package

import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tlgen.TLMethod_bots_updateStarRefProgram;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                k31.u(fcVar.getParentActivity(), uo6.M0((fcVar.c0 || fcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                fcVar.Z.g(fcVar.e0.end_date != 0 ? qka.f((r3 - fcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    cn.h3(fcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                TLMethod_bots_updateStarRefProgram tLMethod_bots_updateStarRefProgram = new TLMethod_bots_updateStarRefProgram();
                tLMethod_bots_updateStarRefProgram.bot = fcVar.getMessagesController().s1(fcVar.V);
                TL_payments.starRefProgram starrefprogram = fcVar.e0;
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
                ef efVar = new ef(3, null, fcVar.getParentActivity());
                efVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(tLMethod_bots_updateStarRefProgram, new tb(fcVar, efVar, b2));
                break;
        }
    }
}
