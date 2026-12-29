// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ io1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: lp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b3) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yv1Var.E8(tLObject);
                                break;
                            default:
                                yv1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new Runnable() { // from class: lp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b2) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yv1Var.E8(tLObject);
                                break;
                            default:
                                yv1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (tL_error == null) {
                    yv1Var.getMessagesController().d4((y1d) tLObject, false);
                    break;
                } else {
                    yv1Var.getClass();
                    break;
                }
            case 3:
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: lp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b4) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yv1Var.E8(tLObject);
                                break;
                            default:
                                yv1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
            case 4:
                yv1Var.O8(tLObject);
                break;
            default:
                final byte b5 = 3;
                nm.h3(new Runnable() { // from class: lp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = false;
                        switch (b5) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(R.string.AppName, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            break;
                                        }
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                yv1Var.E8(tLObject);
                                break;
                            default:
                                yv1Var.y9(tLObject);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
