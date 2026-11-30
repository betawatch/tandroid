// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ an1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 2;
                hl.d3(new Runnable() { // from class: ll1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                cv1Var.m9(tLObject);
                                break;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Da, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = xd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = xd6.M0(2131751228, null);
                                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                cv1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b4 = 1;
                hl.d3(new Runnable() { // from class: ll1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                cv1Var.m9(tLObject);
                                break;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Da, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = xd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = xd6.M0(2131751228, null);
                                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                cv1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    cv1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    cv1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                hl.d3(new Runnable() { // from class: ll1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                cv1Var.m9(tLObject);
                                break;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Da, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = xd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = xd6.M0(2131751228, null);
                                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                cv1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                cv1Var.C8(tLObject);
                break;
            default:
                hl.d3(new Runnable() { // from class: ll1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                cv1Var.m9(tLObject);
                                break;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Da, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = xd6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = xd6.M0(2131751228, null);
                                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                cv1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
