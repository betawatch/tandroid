// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class grc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lrc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ grc(lrc lrcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lrcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                lrcVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            lrcVar.O0(uo6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            lrcVar.O0(uo6.M0(R.string.AppName, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        lrcVar.G0();
                        break;
                    }
                } else if (lrcVar.getParentActivity() != null) {
                    lrcVar.k0(new crc(lrcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                lrcVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        lrcVar.O0(uo6.M0(2131743380, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        lrcVar.O0(uo6.M0(2131743380, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? uo6.G(intValue2, "Seconds", new Object[0]) : uo6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    lrcVar.getMessagesController().B4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new drc(lrcVar, (byte) 3));
                    String M0 = uo6.M0(2131747001, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    efVar.V = uo6.M0(2131743380, null);
                    Dialog showDialog = lrcVar.showDialog(efVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                lrcVar.s0(tL_error);
                break;
            default:
                lrcVar.y0(tL_error);
                break;
        }
    }
}
