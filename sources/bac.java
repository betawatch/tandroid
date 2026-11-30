// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ bac(gac gacVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                gacVar.A0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        gacVar.K0(sc6.M0(2131743578, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        gacVar.K0(sc6.M0(2131743578, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    gacVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                    alertDialog$Builder.j(sc6.M0(2131747550, null), new x9c(gacVar, (byte) 3));
                    String M0 = sc6.M0(2131747155, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = sc6.M0(2131743578, null);
                    Dialog showDialog = gacVar.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                gacVar.A0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            gacVar.K0(sc6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            gacVar.K0(sc6.M0(R.string.AppName, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? sc6.G(intValue2, "Seconds", new Object[0]) : sc6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        gacVar.C0();
                        break;
                    }
                } else if (gacVar.getParentActivity() != null) {
                    gacVar.j0(new w9c(gacVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                gacVar.u0(tL_error);
                break;
            default:
                gacVar.p0(tL_error);
                break;
        }
    }
}
