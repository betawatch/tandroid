// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ gfc(lfc lfcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                lfcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        lfcVar.L0(fg6.M0(2131743528, null), tL_error.text);
                        break;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        lfcVar.L0(fg6.M0(2131743528, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? fg6.G(intValue, "Seconds", new Object[0]) : fg6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    lfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lfcVar.getParentActivity());
                    alertDialog$Builder.j(fg6.M0(2131747506, null), new cfc(lfcVar, (byte) 3));
                    String M0 = fg6.M0(2131747111, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.U = M0;
                    wdVar.S = fg6.M0(2131743528, null);
                    Dialog showDialog = lfcVar.showDialog(wdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 1:
                lfcVar.B0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            lfcVar.L0(fg6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue2 = Utilities.z(tL_error.text).intValue();
                            lfcVar.L0(fg6.M0(R.string.AppName, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue2 < 60 ? fg6.G(intValue2, "Seconds", new Object[0]) : fg6.G(intValue2 / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        lfcVar.D0();
                        break;
                    }
                } else if (lfcVar.getParentActivity() != null) {
                    lfcVar.l0(new bfc(lfcVar, (byte) 5));
                    break;
                }
                break;
            case 2:
                lfcVar.w0(tL_error);
                break;
            default:
                lfcVar.r0(tL_error);
                break;
        }
    }
}
