// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hae implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mae b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ hae(mae maeVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = maeVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mae maeVar = this.b;
        switch (b) {
            case 0:
                maeVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            maeVar.O0(oo6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            maeVar.O0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        maeVar.G0();
                        break;
                    }
                } else if (maeVar.getParentActivity() != null) {
                    maeVar.l0(new dae(maeVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                maeVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        maeVar.O0(oo6.M0(2131743380, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        maeVar.O0(oo6.M0(2131743380, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? oo6.G(intValue2, "Seconds", new Object[0]) : oo6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    maeVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                    alertDialog$Builder.j(oo6.M0(2131747396, null), new eae(maeVar, (byte) 3));
                    String M0 = oo6.M0(2131747001, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    dfVar.V = oo6.M0(2131743380, null);
                    Dialog showDialog = maeVar.showDialog(dfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                maeVar.t0(tL_error);
                break;
            default:
                maeVar.y0(tL_error);
                break;
        }
    }
}
