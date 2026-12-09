// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class agc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ agc(fgc fgcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = fgcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                fgcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        fgcVar.L0(kh6.M0(2131743519, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        fgcVar.L0(kh6.M0(2131743519, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    fgcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                    alertDialog$Builder.j(kh6.M0(2131747497, null), new wfc(fgcVar, (byte) 3));
                    String M0 = kh6.M0(2131747102, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = kh6.M0(2131743519, null);
                    Dialog showDialog = fgcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                fgcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            fgcVar.L0(kh6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            fgcVar.L0(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue2 < 60 ? kh6.G(intValue2, "Seconds", new Object[0]) : kh6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        fgcVar.D0();
                        break;
                    }
                } else if (fgcVar.getParentActivity() != null) {
                    fgcVar.l0(new vfc(fgcVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                fgcVar.w0(tL_error);
                break;
            default:
                fgcVar.r0(tL_error);
                break;
        }
    }
}
