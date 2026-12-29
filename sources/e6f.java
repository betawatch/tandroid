// default package

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6f b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ e6f(i6f i6fVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = i6fVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                i6fVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("CODE_INVALID")) {
                        if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                            i6fVar.O0(fj6.M0(R.string.AppName, null), tL_error.text);
                            break;
                        } else {
                            int intValue = Utilities.A(tL_error.text).intValue();
                            i6fVar.O0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        i6fVar.G0();
                        break;
                    }
                } else if (i6fVar.getParentActivity() != null) {
                    i6fVar.l0(new a6f(i6fVar, (byte) 5));
                    break;
                }
                break;
            case 1:
                i6fVar.E0();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        i6fVar.O0(fj6.M0(2131743346, null), tL_error.text);
                        break;
                    } else {
                        int intValue2 = Utilities.A(tL_error.text).intValue();
                        i6fVar.O0(fj6.M0(2131743346, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? fj6.G(intValue2, "Seconds", new Object[0]) : fj6.G(intValue2 / 60, "Minutes", new Object[0])));
                        break;
                    }
                } else {
                    i6fVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new b6f(i6fVar, (byte) 2));
                    String M0 = fj6.M0(2131746968, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    zeVar.V = fj6.M0(2131743346, null);
                    Dialog showDialog = i6fVar.showDialog(zeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                }
                break;
            case 2:
                i6fVar.t0(tL_error);
                break;
            default:
                i6fVar.y0(tL_error);
                break;
        }
    }
}
