// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ncc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ncc(scc sccVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = sccVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.A0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        sccVar.K0(ve6.M0(2131743578, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        sccVar.K0(ve6.M0(2131743578, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    sccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sccVar.getParentActivity());
                    alertDialog$Builder.j(ve6.M0(2131747550, null), new jcc(sccVar, (byte) 3));
                    String M0 = ve6.M0(2131747155, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = ve6.M0(2131743578, null);
                    Dialog showDialog = sccVar.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                sccVar.A0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            sccVar.K0(ve6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            sccVar.K0(ve6.M0(R.string.AppName, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ve6.G(intValue2, "Seconds", new Object[0]) : ve6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        sccVar.C0();
                        break;
                    }
                } else if (sccVar.getParentActivity() != null) {
                    sccVar.k0(new icc(sccVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                sccVar.v0(tL_error);
                break;
            default:
                sccVar.q0(tL_error);
                break;
        }
    }
}
