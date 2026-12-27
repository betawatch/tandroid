// default package

import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                f31.u(fcVar.getParentActivity(), oo6.M0((fcVar.c0 || fcVar.e0.end_date != 0) ? 2131754299 : 2131754312, null));
                break;
            case 1:
                fcVar.Z.g(fcVar.e0.end_date != 0 ? jka.f((r3 - fcVar.getConnectionsManager().getCurrentTime()) * 1000) : null, true);
                if (fcVar.e0.end_date != 0 && fcVar.h0) {
                    an.i3(fcVar.b0, 1000L);
                    break;
                }
                break;
            default:
                owc owcVar = new owc();
                owcVar.bot = fcVar.getMessagesController().s1(fcVar.V);
                TL_payments.starRefProgram starrefprogram = fcVar.e0;
                owcVar.commission_permille = starrefprogram.commission_permille;
                int i = starrefprogram.duration_months;
                owcVar.duration_months = i;
                int i2 = owcVar.flags;
                if (i > 0) {
                    owcVar.flags = i2 | 1;
                    starrefprogram.duration_months = i | 1;
                } else {
                    owcVar.flags = i2 & (-2);
                    starrefprogram.duration_months = i & (-2);
                }
                df dfVar = new df(3, null, fcVar.getParentActivity());
                dfVar.r(150L);
                fcVar.getConnectionsManager().sendRequest(owcVar, new tb(fcVar, dfVar, b2));
                break;
        }
    }
}
