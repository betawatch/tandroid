// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ibc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ibc(nbc nbcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = nbcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.A0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        nbcVar.K0(xd6.M0(2131743578, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        nbcVar.K0(xd6.M0(2131743578, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    nbcVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nbcVar.getParentActivity());
                    alertDialog$Builder.j(xd6.M0(2131747550, null), new ebc(nbcVar, (byte) 3));
                    String M0 = xd6.M0(2131747155, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.U = M0;
                    idVar.S = xd6.M0(2131743578, null);
                    Dialog showDialog = nbcVar.showDialog(idVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                nbcVar.A0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            nbcVar.K0(xd6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            nbcVar.K0(xd6.M0(R.string.AppName, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? xd6.G(intValue2, "Seconds", new Object[0]) : xd6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        nbcVar.C0();
                        break;
                    }
                } else if (nbcVar.getParentActivity() != null) {
                    nbcVar.k0(new dbc(nbcVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                nbcVar.v0(tL_error);
                break;
            default:
                nbcVar.q0(tL_error);
                break;
        }
    }
}
