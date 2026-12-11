// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ go1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: nm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                hw1Var.o9(tLObject);
                                break;
                            case 1:
                                hw1 hw1Var2 = hw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(hw1Var2)) {
                                            m41 b0 = m41.b0(hw1Var2);
                                            if (!hw1Var2.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                hw1 hw1Var3 = hw1Var;
                                TLObject tLObject3 = tLObject;
                                hw1Var3.G5 = 0;
                                if (tLObject3 == null && hw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var3.Ha, hw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = jh6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = jh6.M0(2131751230, null);
                                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                    hw1Var3.showDialog(alertDialog$Builder.a);
                                    ws1 ws1Var = hw1Var3.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M1(null, null, false);
                                        hw1Var3.E7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hw1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b4 = 2;
                am.f3(new Runnable() { // from class: nm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                hw1Var.o9(tLObject);
                                break;
                            case 1:
                                hw1 hw1Var2 = hw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(hw1Var2)) {
                                            m41 b0 = m41.b0(hw1Var2);
                                            if (!hw1Var2.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                hw1 hw1Var3 = hw1Var;
                                TLObject tLObject3 = tLObject;
                                hw1Var3.G5 = 0;
                                if (tLObject3 == null && hw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var3.Ha, hw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = jh6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = jh6.M0(2131751230, null);
                                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                    hw1Var3.showDialog(alertDialog$Builder.a);
                                    ws1 ws1Var = hw1Var3.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M1(null, null, false);
                                        hw1Var3.E7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hw1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    hw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    hw1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                am.f3(new Runnable() { // from class: nm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                hw1Var.o9(tLObject);
                                break;
                            case 1:
                                hw1 hw1Var2 = hw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(hw1Var2)) {
                                            m41 b0 = m41.b0(hw1Var2);
                                            if (!hw1Var2.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                hw1 hw1Var3 = hw1Var;
                                TLObject tLObject3 = tLObject;
                                hw1Var3.G5 = 0;
                                if (tLObject3 == null && hw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var3.Ha, hw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = jh6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = jh6.M0(2131751230, null);
                                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                    hw1Var3.showDialog(alertDialog$Builder.a);
                                    ws1 ws1Var = hw1Var3.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M1(null, null, false);
                                        hw1Var3.E7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hw1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                hw1Var.E8(tLObject);
                break;
            default:
                am.f3(new Runnable() { // from class: nm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                hw1Var.o9(tLObject);
                                break;
                            case 1:
                                hw1 hw1Var2 = hw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(hw1Var2)) {
                                            m41 b0 = m41.b0(hw1Var2);
                                            if (!hw1Var2.k8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                hw1 hw1Var3 = hw1Var;
                                TLObject tLObject3 = tLObject;
                                hw1Var3.G5 = 0;
                                if (tLObject3 == null && hw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var3.Ha, hw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = jh6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = jh6.M0(2131751230, null);
                                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                    hw1Var3.showDialog(alertDialog$Builder.a);
                                    ws1 ws1Var = hw1Var3.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M1(null, null, false);
                                        hw1Var3.E7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hw1Var.u8(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
