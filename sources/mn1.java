// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ mn1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 2;
                gl.d3(new Runnable() { // from class: xl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                ov1Var.m9(tLObject);
                                break;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131751228, null);
                                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                ov1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b4 = 1;
                gl.d3(new Runnable() { // from class: xl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                ov1Var.m9(tLObject);
                                break;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131751228, null);
                                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                ov1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    ov1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    ov1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                gl.d3(new Runnable() { // from class: xl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                ov1Var.m9(tLObject);
                                break;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131751228, null);
                                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                ov1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                ov1Var.C8(tLObject);
                break;
            default:
                gl.d3(new Runnable() { // from class: xl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                ov1Var.m9(tLObject);
                                break;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = ve6.M0(2131751228, null);
                                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ae4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            default:
                                ov1Var.s8(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
