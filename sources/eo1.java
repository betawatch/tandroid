// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ eo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: lm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                gw1Var.n9(tLObject);
                                break;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                gw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b4 = 2;
                ul.e3(new Runnable() { // from class: lm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                gw1Var.n9(tLObject);
                                break;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                gw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    gw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    gw1Var.getClass();
                    break;
                }
            case 3:
                final byte b5 = 3;
                ul.e3(new Runnable() { // from class: lm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                gw1Var.n9(tLObject);
                                break;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                gw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                gw1Var.D8(tLObject);
                break;
            default:
                ul.e3(new Runnable() { // from class: lm1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                gw1Var.n9(tLObject);
                                break;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                gw1Var.t8(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
