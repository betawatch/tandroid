// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ jdc(odc odcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = odcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                odcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        odcVar.L0(of6.M0(2131743572, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        odcVar.L0(of6.M0(2131743572, null), of6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? of6.G(intValue, "Seconds", new Object[0]) : of6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    odcVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(odcVar.getParentActivity());
                    alertDialog$Builder.j(of6.M0(2131747545, null), new fdc(odcVar, (byte) 3));
                    String M0 = of6.M0(2131747150, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.U = M0;
                    pdVar.S = of6.M0(2131743572, null);
                    Dialog showDialog = odcVar.showDialog(pdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                odcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            odcVar.L0(of6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            odcVar.L0(of6.M0(R.string.AppName, null), of6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? of6.G(intValue2, "Seconds", new Object[0]) : of6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        odcVar.D0();
                        break;
                    }
                } else if (odcVar.getParentActivity() != null) {
                    odcVar.l0(new edc(odcVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                odcVar.w0(tL_error);
                break;
            default:
                odcVar.r0(tL_error);
                break;
        }
    }
}
