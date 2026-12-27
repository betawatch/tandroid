// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ sp1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: kq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                rx1Var.E8(tLObject);
                                break;
                            default:
                                rx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new Runnable() { // from class: kq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                rx1Var.E8(tLObject);
                                break;
                            default:
                                rx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    rx1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    rx1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: kq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                rx1Var.E8(tLObject);
                                break;
                            default:
                                rx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                rx1Var.O8(tLObject);
                break;
            default:
                final byte b5 = 3;
                an.h3(new Runnable() { // from class: kq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                rx1Var.E8(tLObject);
                                break;
                            default:
                                rx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
