// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class psc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ usc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ psc(usc uscVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uscVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                uscVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            uscVar.O0(xo6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            uscVar.O0(xo6.M0(R.string.AppName, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        uscVar.G0();
                        break;
                    }
                } else if (uscVar.getParentActivity() != null) {
                    uscVar.k0(new lsc(uscVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                uscVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        uscVar.O0(xo6.M0(2131743377, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        uscVar.O0(xo6.M0(2131743377, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? xo6.G(intValue2, "Seconds", new Object[0]) : xo6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    uscVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uscVar.getParentActivity());
                    alertDialog$Builder.j(xo6.M0(2131747393, null), new msc(uscVar, (byte) 3));
                    String M0 = xo6.M0(2131746998, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    efVar.V = xo6.M0(2131743377, null);
                    Dialog showDialog = uscVar.showDialog(efVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                uscVar.s0(tL_error);
                break;
            default:
                uscVar.y0(tL_error);
                break;
        }
    }
}
