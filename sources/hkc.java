// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lkc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ hkc(lkc lkcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lkcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                lkcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            lkcVar.H0(wi6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            lkcVar.H0(wi6.M0(R.string.AppName, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        lkcVar.z0();
                        break;
                    }
                } else if (lkcVar.getParentActivity() != null) {
                    lkcVar.d0(new dkc(lkcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                lkcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        lkcVar.H0(wi6.M0(2131743408, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        lkcVar.H0(wi6.M0(2131743408, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue2 < 60 ? wi6.G(intValue2, "Seconds", new Object[0]) : wi6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    lkcVar.getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new ekc(lkcVar, (byte) 3));
                    String M0 = wi6.M0(2131747029, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = wi6.M0(2131743408, null);
                    Dialog showDialog = lkcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                lkcVar.l0(tL_error);
                break;
            default:
                lkcVar.r0(tL_error);
                break;
        }
    }
}
