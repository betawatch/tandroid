// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ iqc(mqc mqcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mqcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            mqcVar.O0(on6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            mqcVar.O0(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        mqcVar.G0();
                        break;
                    }
                } else if (mqcVar.getParentActivity() != null) {
                    mqcVar.k0(new eqc(mqcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                mqcVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        mqcVar.O0(on6.M0(2131743453, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        mqcVar.O0(on6.M0(2131743453, null), on6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? on6.G(intValue2, "Seconds", new Object[0]) : on6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    mqcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                    alertDialog$Builder.j(on6.M0(2131747437, null), new fqc(mqcVar, (byte) 3));
                    String M0 = on6.M0(2131747042, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.X = M0;
                    eeVar.V = on6.M0(2131743453, null);
                    Dialog showDialog = mqcVar.showDialog(eeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                mqcVar.s0(tL_error);
                break;
            default:
                mqcVar.x0(tL_error);
                break;
        }
    }
}
