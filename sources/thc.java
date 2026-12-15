// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class thc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ thc(xhc xhcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xhcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                xhcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            xhcVar.H0(ki6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            xhcVar.H0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        xhcVar.z0();
                        break;
                    }
                } else if (xhcVar.getParentActivity() != null) {
                    xhcVar.e0(new phc(xhcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                xhcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        xhcVar.H0(ki6.M0(2131743489, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        xhcVar.H0(ki6.M0(2131743489, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    xhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xhcVar.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131747473, null), new qhc(xhcVar, (byte) 3));
                    String M0 = ki6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = ki6.M0(2131743489, null);
                    Dialog showDialog = xhcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                xhcVar.m0(tL_error);
                break;
            default:
                xhcVar.r0(tL_error);
                break;
        }
    }
}
