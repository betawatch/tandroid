// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ pcc(ucc uccVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uccVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        uccVar.L0(ue6.M0(2131743573, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        uccVar.L0(ue6.M0(2131743573, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    uccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                    alertDialog$Builder.j(ue6.M0(2131747545, null), new lcc(uccVar, (byte) 3));
                    String M0 = ue6.M0(2131747150, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = ue6.M0(2131743573, null);
                    Dialog showDialog = uccVar.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                uccVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            uccVar.L0(ue6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            uccVar.L0(ue6.M0(R.string.AppName, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ue6.G(intValue2, "Seconds", new Object[0]) : ue6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        uccVar.D0();
                        break;
                    }
                } else if (uccVar.getParentActivity() != null) {
                    uccVar.l0(new kcc(uccVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                uccVar.w0(tL_error);
                break;
            default:
                uccVar.r0(tL_error);
                break;
        }
    }
}
