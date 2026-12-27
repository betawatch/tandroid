// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tbe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ybe b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ tbe(ybe ybeVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ybeVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                ybeVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            ybeVar.O0(qo6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            ybeVar.O0(qo6.M0(R.string.AppName, null), qo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? qo6.G(intValue, "Seconds", new Object[0]) : qo6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        ybeVar.G0();
                        break;
                    }
                } else if (ybeVar.getParentActivity() != null) {
                    ybeVar.l0(new pbe(ybeVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                ybeVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        ybeVar.O0(qo6.M0(2131743380, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        ybeVar.O0(qo6.M0(2131743380, null), qo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? qo6.G(intValue2, "Seconds", new Object[0]) : qo6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    ybeVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new qbe(ybeVar, (byte) 3));
                    String M0 = qo6.M0(2131747001, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    dfVar.V = qo6.M0(2131743380, null);
                    Dialog showDialog = ybeVar.showDialog(dfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                ybeVar.t0(tL_error);
                break;
            default:
                ybeVar.y0(tL_error);
                break;
        }
    }
}
