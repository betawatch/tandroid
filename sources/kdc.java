// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ kdc(pdc pdcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = pdcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        pdcVar.L0(qf6.M0(2131743570, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        pdcVar.L0(qf6.M0(2131743570, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    pdcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                    alertDialog$Builder.j(qf6.M0(2131747545, null), new gdc(pdcVar, (byte) 3));
                    String M0 = qf6.M0(2131747150, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    qdVar.S = qf6.M0(2131743570, null);
                    Dialog showDialog = pdcVar.showDialog(qdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                pdcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            pdcVar.L0(qf6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            pdcVar.L0(qf6.M0(R.string.AppName, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? qf6.G(intValue2, "Seconds", new Object[0]) : qf6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        pdcVar.D0();
                        break;
                    }
                } else if (pdcVar.getParentActivity() != null) {
                    pdcVar.l0(new fdc(pdcVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                pdcVar.w0(tL_error);
                break;
            default:
                pdcVar.r0(tL_error);
                break;
        }
    }
}
