// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ rhc(vhc vhcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            vhcVar.H0(ii6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            vhcVar.H0(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        vhcVar.z0();
                        break;
                    }
                } else if (vhcVar.getParentActivity() != null) {
                    vhcVar.e0(new nhc(vhcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                vhcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        vhcVar.H0(ii6.M0(2131743489, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        vhcVar.H0(ii6.M0(2131743489, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ii6.G(intValue2, "Seconds", new Object[0]) : ii6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    vhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                    alertDialog$Builder.j(ii6.M0(2131747473, null), new ohc(vhcVar, (byte) 3));
                    String M0 = ii6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = ii6.M0(2131743489, null);
                    Dialog showDialog = vhcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                vhcVar.m0(tL_error);
                break;
            default:
                vhcVar.r0(tL_error);
                break;
        }
    }
}
