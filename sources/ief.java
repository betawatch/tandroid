// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ief implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mef b;
    public final /* synthetic */ bvb c;

    public /* synthetic */ ief(mef mefVar, bvb bvbVar, byte b) {
        this.a = b;
        this.b = mefVar;
        this.c = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvb bvbVar = this.c;
        mef mefVar = this.b;
        switch (b) {
            case 0:
                mefVar.E0();
                if (bvbVar != null) {
                    if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                        mefVar.O0(md6.M0(2131743282, null), bvbVar.text);
                        break;
                    } else {
                        int intValue = Utilities.A(bvbVar.text).intValue();
                        mefVar.O0(md6.M0(2131743282, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    mefVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                    alertDialog$Builder.j(md6.M0(2131747363, null), new fef(mefVar, (byte) 2));
                    String M0 = md6.M0(2131746968, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.X = M0;
                    bfVar.V = md6.M0(2131743282, null);
                    Dialog showDialog = mefVar.showDialog(bfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                mefVar.E0();
                if (bvbVar != null) {
                    if (!bvbVar.text.startsWith("CODE_INVALID")) {
                        if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                            mefVar.O0(md6.M0(R.string.AppName, null), bvbVar.text);
                            break;
                        } else {
                            int intValue2 = Utilities.A(bvbVar.text).intValue();
                            mefVar.O0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? md6.G(intValue2, "Seconds", new Object[0]) : md6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        mefVar.G0();
                        break;
                    }
                } else if (mefVar.getParentActivity() != null) {
                    mefVar.j0(new eef(mefVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                mefVar.t0(bvbVar);
                break;
            default:
                mefVar.y0(bvbVar);
                break;
        }
    }
}
