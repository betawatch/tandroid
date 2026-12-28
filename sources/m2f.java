// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m2f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2f b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ m2f(q2f q2fVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = q2fVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                q2fVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            q2fVar.O0(ki6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.A(tL_error.text).intValue();
                            q2fVar.O0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        q2fVar.G0();
                        break;
                    }
                } else if (q2fVar.getParentActivity() != null) {
                    q2fVar.l0(new i2f(q2fVar, (byte) 5));
                    break;
                }
                break;
            case 1:
                q2fVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        q2fVar.O0(ki6.M0(2131743380, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.A(tL_error.text).intValue();
                        q2fVar.O0(ki6.M0(2131743380, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    q2fVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new j2f(q2fVar, (byte) 2));
                    String M0 = ki6.M0(2131747001, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    zeVar.V = ki6.M0(2131743380, null);
                    Dialog showDialog = q2fVar.showDialog(zeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                q2fVar.t0(tL_error);
                break;
            default:
                q2fVar.y0(tL_error);
                break;
        }
    }
}
