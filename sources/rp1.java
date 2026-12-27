// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ rp1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: jq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                qx1 qx1Var2 = qx1Var;
                                TLObject tLObject2 = tLObject;
                                qx1Var2.L5 = 0;
                                if (tLObject2 == null && qx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var2.Na, qx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = oo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = oo6.M0(2131751194, null);
                                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                    qx1Var2.showDialog(alertDialog$Builder.a);
                                    du1 du1Var = qx1Var2.e0;
                                    if (du1Var != null) {
                                        du1Var.T1(null, null, false);
                                        qx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                qx1 qx1Var3 = qx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (w51.a(qx1Var3)) {
                                            w51 b0 = w51.b0(qx1Var3);
                                            if (!qx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                qx1Var.E8(tLObject);
                                break;
                            default:
                                qx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new Runnable() { // from class: jq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                qx1 qx1Var2 = qx1Var;
                                TLObject tLObject2 = tLObject;
                                qx1Var2.L5 = 0;
                                if (tLObject2 == null && qx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var2.Na, qx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = oo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = oo6.M0(2131751194, null);
                                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                    qx1Var2.showDialog(alertDialog$Builder.a);
                                    du1 du1Var = qx1Var2.e0;
                                    if (du1Var != null) {
                                        du1Var.T1(null, null, false);
                                        qx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                qx1 qx1Var3 = qx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (w51.a(qx1Var3)) {
                                            w51 b0 = w51.b0(qx1Var3);
                                            if (!qx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                qx1Var.E8(tLObject);
                                break;
                            default:
                                qx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    qx1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    qx1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: jq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                qx1 qx1Var2 = qx1Var;
                                TLObject tLObject2 = tLObject;
                                qx1Var2.L5 = 0;
                                if (tLObject2 == null && qx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var2.Na, qx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = oo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = oo6.M0(2131751194, null);
                                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                    qx1Var2.showDialog(alertDialog$Builder.a);
                                    du1 du1Var = qx1Var2.e0;
                                    if (du1Var != null) {
                                        du1Var.T1(null, null, false);
                                        qx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                qx1 qx1Var3 = qx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (w51.a(qx1Var3)) {
                                            w51 b0 = w51.b0(qx1Var3);
                                            if (!qx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                qx1Var.E8(tLObject);
                                break;
                            default:
                                qx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                qx1Var.O8(tLObject);
                break;
            default:
                final byte b5 = 3;
                an.h3(new Runnable() { // from class: jq1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                qx1 qx1Var2 = qx1Var;
                                TLObject tLObject2 = tLObject;
                                qx1Var2.L5 = 0;
                                if (tLObject2 == null && qx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var2.Na, qx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = oo6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = oo6.M0(2131751194, null);
                                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                    qx1Var2.showDialog(alertDialog$Builder.a);
                                    du1 du1Var = qx1Var2.e0;
                                    if (du1Var != null) {
                                        du1Var.T1(null, null, false);
                                        qx1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                qx1 qx1Var3 = qx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (w51.a(qx1Var3)) {
                                            w51 b0 = w51.b0(qx1Var3);
                                            if (!qx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                qx1Var.E8(tLObject);
                                break;
                            default:
                                qx1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
