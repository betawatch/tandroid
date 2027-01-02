// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ gn1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: wn1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                ku1 ku1Var2 = ku1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    jvb jvbVar = (jvb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jvbVar.link));
                                        if (d41.a(ku1Var2)) {
                                            d41 b0 = d41.b0(ku1Var2);
                                            if (!ku1Var2.u8() && jvbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                ku1 ku1Var3 = ku1Var;
                                TLObject tLObject3 = tLObject;
                                ku1Var3.L5 = 0;
                                if (tLObject3 == null && ku1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var3.Na, ku1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = md6.M0(2131751194, null);
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    ku1Var3.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = ku1Var3.e0;
                                    if (pr1Var != null) {
                                        pr1Var.U1(null, null, false);
                                        ku1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ku1Var.E8(tLObject);
                                break;
                            default:
                                ku1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: wn1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                ku1 ku1Var2 = ku1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    jvb jvbVar = (jvb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jvbVar.link));
                                        if (d41.a(ku1Var2)) {
                                            d41 b0 = d41.b0(ku1Var2);
                                            if (!ku1Var2.u8() && jvbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                ku1 ku1Var3 = ku1Var;
                                TLObject tLObject3 = tLObject;
                                ku1Var3.L5 = 0;
                                if (tLObject3 == null && ku1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var3.Na, ku1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = md6.M0(2131751194, null);
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    ku1Var3.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = ku1Var3.e0;
                                    if (pr1Var != null) {
                                        pr1Var.U1(null, null, false);
                                        ku1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ku1Var.E8(tLObject);
                                break;
                            default:
                                ku1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (bvbVar == null) {
                    ku1Var.getMessagesController().d4((k8d) tLObject, false);
                    break;
                } else {
                    ku1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: wn1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                ku1 ku1Var2 = ku1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    jvb jvbVar = (jvb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jvbVar.link));
                                        if (d41.a(ku1Var2)) {
                                            d41 b0 = d41.b0(ku1Var2);
                                            if (!ku1Var2.u8() && jvbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                ku1 ku1Var3 = ku1Var;
                                TLObject tLObject3 = tLObject;
                                ku1Var3.L5 = 0;
                                if (tLObject3 == null && ku1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var3.Na, ku1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = md6.M0(2131751194, null);
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    ku1Var3.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = ku1Var3.e0;
                                    if (pr1Var != null) {
                                        pr1Var.U1(null, null, false);
                                        ku1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ku1Var.E8(tLObject);
                                break;
                            default:
                                ku1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                ku1Var.O8(tLObject);
                break;
            default:
                final byte b5 = 3;
                pm.h3(new Runnable() { // from class: wn1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                ku1 ku1Var2 = ku1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    jvb jvbVar = (jvb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jvbVar.link));
                                        if (d41.a(ku1Var2)) {
                                            d41 b0 = d41.b0(ku1Var2);
                                            if (!ku1Var2.u8() && jvbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                ku1 ku1Var3 = ku1Var;
                                TLObject tLObject3 = tLObject;
                                ku1Var3.L5 = 0;
                                if (tLObject3 == null && ku1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ku1Var3.Na, ku1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = md6.M0(2131751194, null);
                                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                    ku1Var3.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = ku1Var3.e0;
                                    if (pr1Var != null) {
                                        pr1Var.U1(null, null, false);
                                        ku1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ku1Var.E8(tLObject);
                                break;
                            default:
                                ku1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
