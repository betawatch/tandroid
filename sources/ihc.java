// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ihc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mhc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ihc(mhc mhcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mhcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                mhcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            mhcVar.H0(fi6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error.text).intValue();
                            mhcVar.H0(fi6.M0(R.string.AppName, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        mhcVar.z0();
                        break;
                    }
                } else if (mhcVar.getParentActivity() != null) {
                    mhcVar.e0(new ehc(mhcVar, (byte) 4));
                    break;
                }
                break;
            case 1:
                mhcVar.x0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        mhcVar.H0(fi6.M0(2131743489, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.z(tL_error.text).intValue();
                        mhcVar.H0(fi6.M0(2131743489, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? fi6.G(intValue2, "Seconds", new Object[0]) : fi6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    mhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mhcVar.getParentActivity());
                    alertDialog$Builder.j(fi6.M0(2131747473, null), new fhc(mhcVar, (byte) 3));
                    String M0 = fi6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = fi6.M0(2131743489, null);
                    Dialog showDialog = mhcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                mhcVar.m0(tL_error);
                break;
            default:
                mhcVar.r0(tL_error);
                break;
        }
    }
}
