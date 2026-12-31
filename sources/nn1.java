// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ nn1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: do1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                wu1Var.E8(tLObject);
                                break;
                            default:
                                wu1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: do1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                wu1Var.E8(tLObject);
                                break;
                            default:
                                wu1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (jxbVar == null) {
                    wu1Var.getMessagesController().d4((g8d) tLObject, false);
                    break;
                } else {
                    wu1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: do1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                wu1Var.E8(tLObject);
                                break;
                            default:
                                wu1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                wu1Var.O8(tLObject);
                break;
            default:
                final byte b5 = 3;
                pm.h3(new Runnable() { // from class: do1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                wu1Var.E8(tLObject);
                                break;
                            default:
                                wu1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
