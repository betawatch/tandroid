// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ tl6(bm6 bm6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = bm6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        final bm6 bm6Var = this.b;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                zl6 zl6Var = bm6Var.a;
                po6 po6Var = bm6Var.d0;
                po6Var.O1(false, true);
                if (tL_error == null) {
                    bm6Var.I = false;
                    po6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", bm6Var.M);
                    bundle.putString("ephone", bm6Var.N);
                    bundle.putString("phoneFormated", bm6Var.P);
                    bundle.putString("phoneHash", bm6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof k5d) {
                        k5d k5dVar = (k5d) tLObject;
                        po6Var.v0 = k5dVar.sim_check_required;
                        o9d o9dVar = k5dVar.terms_of_service;
                        if (o9dVar != null) {
                            po6Var.y0 = o9dVar;
                        }
                        bm6Var.n(new Runnable() { // from class: xl6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                bm6 bm6Var2 = bm6Var;
                                switch (b4) {
                                    case 0:
                                        bm6Var2.d0.a2(5, true, bundle2, false);
                                        break;
                                    default:
                                        bm6Var2.d0.a2(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        bm6Var.n(new oz5(bm6Var, tLObject, bundle, (byte) 28));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    wkd wkdVar = new wkd();
                    i = ((e) po6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new rl6(bm6Var, str, b3), 10);
                } else {
                    bm6Var.I = false;
                    po6Var.b2(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751127, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (tL_error.text.contains("CODE_EMPTY") || tL_error.text.contains("CODE_INVALID") || tL_error.text.contains("EMAIL_CODE_INVALID") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                        ul6 ul6Var = bm6Var.W;
                        am6 am6Var = bm6Var.U;
                        byte b4 = 3;
                        try {
                            zl6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            hm2[] hm2VarArr = zl6Var.f;
                            if (i2 < hm2VarArr.length) {
                                hm2VarArr[i2].setText("");
                                zl6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (am6Var.getCurrentView() == bm6Var.e) {
                                    am6Var.showNext();
                                    nm.Y3(bm6Var.h, false, 1.0f, true, true);
                                }
                                zl6Var.f[0].requestFocus();
                                nm.F3(10.0f, zl6Var, new ul6(bm6Var, b4));
                                bm6Var.removeCallbacks(ul6Var);
                                bm6Var.postDelayed(ul6Var, 5000L);
                                bm6Var.V = true;
                            }
                        }
                    } else if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751123, null));
                    } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751120, null));
                    } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        po6Var.a2(0, true, null, true);
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                    } else {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                    }
                    if (zl6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            hm2[] hm2VarArr2 = zl6Var.f;
                            if (i3 < hm2VarArr2.length) {
                                hm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                hm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    zl6Var.e = false;
                }
                bm6Var.J = null;
                break;
            default:
                bm6Var.I = false;
                po6 po6Var2 = bm6Var.d0;
                po6Var2.b2(false, true);
                if (tL_error != null) {
                    po6Var2.P1(ki6.M0(2131745632, null), tL_error.text);
                    break;
                } else {
                    p3d p3dVar = (p3d) tLObject;
                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                        p3dVar.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", bm6Var.P);
                        bundle2.putString("phoneHash", bm6Var.Q);
                        bundle2.putString("code", str);
                        bm6Var.n(new Runnable() { // from class: xl6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                bm6 bm6Var2 = bm6Var;
                                switch (b42) {
                                    case 0:
                                        bm6Var2.d0.a2(5, true, bundle22, false);
                                        break;
                                    default:
                                        bm6Var2.d0.a2(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ tl6(bm6 bm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = bm6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
