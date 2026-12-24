// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ bo1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: xo1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                zv1Var.s8(tLObject);
                                break;
                            default:
                                zv1Var.m9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.g3(new Runnable() { // from class: xo1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                zv1Var.s8(tLObject);
                                break;
                            default:
                                zv1Var.m9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    zv1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    zv1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                bm.g3(new Runnable() { // from class: xo1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                zv1Var.s8(tLObject);
                                break;
                            default:
                                zv1Var.m9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                zv1Var.C8(tLObject);
                break;
            default:
                final byte b5 = 3;
                bm.g3(new Runnable() { // from class: xo1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                zv1Var.s8(tLObject);
                                break;
                            default:
                                zv1Var.m9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
