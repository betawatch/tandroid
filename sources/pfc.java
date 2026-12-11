// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ pfc(tfc tfcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = tfcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                tfcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            tfcVar.H0(jh6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            tfcVar.H0(jh6.M0(R.string.AppName, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        tfcVar.z0();
                        break;
                    }
                } else if (tfcVar.getParentActivity() != null) {
                    tfcVar.e0(new lfc(tfcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                tfcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        tfcVar.H0(jh6.M0(2131743505, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        tfcVar.H0(jh6.M0(2131743505, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? jh6.G(intValue2, "Seconds", new Object[0]) : jh6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    tfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                    alertDialog$Builder.j(jh6.M0(2131747489, null), new mfc(tfcVar, (byte) 3));
                    String M0 = jh6.M0(2131747094, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.U = M0;
                    ceVar.S = jh6.M0(2131743505, null);
                    Dialog showDialog = tfcVar.showDialog(ceVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                tfcVar.m0(tL_error);
                break;
            default:
                tfcVar.r0(tL_error);
                break;
        }
    }
}
