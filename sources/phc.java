// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class phc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ phc(thc thcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = thcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            thcVar.H0(hi6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            thcVar.H0(hi6.M0(R.string.AppName, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? hi6.G(intValue, "Seconds", new Object[0]) : hi6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        thcVar.z0();
                        break;
                    }
                } else if (thcVar.getParentActivity() != null) {
                    thcVar.e0(new lhc(thcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                thcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        thcVar.H0(hi6.M0(2131743489, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        thcVar.H0(hi6.M0(2131743489, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? hi6.G(intValue2, "Seconds", new Object[0]) : hi6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    thcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                    alertDialog$Builder.j(hi6.M0(2131747473, null), new mhc(thcVar, (byte) 3));
                    String M0 = hi6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = hi6.M0(2131743489, null);
                    Dialog showDialog = thcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                thcVar.m0(tL_error);
                break;
            default:
                thcVar.r0(tL_error);
                break;
        }
    }
}
