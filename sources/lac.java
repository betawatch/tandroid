// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rac b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ lac(rac racVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = racVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        rac racVar = this.b;
        switch (b) {
            case 0:
                racVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        racVar.L0(nd6.M0(2131743554, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        racVar.L0(nd6.M0(2131743554, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    racVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(racVar.getParentActivity());
                    alertDialog$Builder.j(nd6.M0(2131747526, null), new hac(racVar, (byte) 3));
                    String M0 = nd6.M0(2131747131, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.U = M0;
                    ieVar.S = nd6.M0(2131743554, null);
                    Dialog showDialog = racVar.showDialog(ieVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                racVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            racVar.L0(nd6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            racVar.L0(nd6.M0(R.string.AppName, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue2 < 60 ? nd6.G(intValue2, "Seconds", new Object[0]) : nd6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        racVar.D0();
                        break;
                    }
                } else if (racVar.getParentActivity() != null) {
                    racVar.l0(new gac(racVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                racVar.w0(tL_error);
                break;
            default:
                racVar.r0(tL_error);
                break;
        }
    }
}
