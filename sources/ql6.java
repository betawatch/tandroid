// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xl6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ ql6(xl6 xl6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = xl6Var;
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
        final xl6 xl6Var = this.b;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                vl6 vl6Var = xl6Var.a;
                ko6 ko6Var = xl6Var.a0;
                ko6Var.z1(false, true);
                if (tL_error == null) {
                    xl6Var.F = false;
                    ko6Var.M1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", xl6Var.J);
                    bundle.putString("ephone", xl6Var.K);
                    bundle.putString("phoneFormated", xl6Var.M);
                    bundle.putString("phoneHash", xl6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ko6Var.u0 = tL_help_termsOfService;
                        }
                        xl6Var.n(new Runnable() { // from class: tl6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                xl6 xl6Var2 = xl6Var;
                                switch (b4) {
                                    case 0:
                                        xl6Var2.a0.L1(5, true, bundle2, false);
                                        break;
                                    default:
                                        xl6Var2.a0.L1(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        xl6Var.n(new rz5(xl6Var, tLObject, bundle, (byte) 25));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ko6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ol6(xl6Var, str, b3), 10);
                } else {
                    xl6Var.F = false;
                    ko6Var.M1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751163, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131748900, "InvalidPhoneNumber"));
                    } else if (tL_error.text.contains("CODE_EMPTY") || tL_error.text.contains("CODE_INVALID") || tL_error.text.contains("EMAIL_CODE_INVALID") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                        rl6 rl6Var = xl6Var.T;
                        wl6 wl6Var = xl6Var.R;
                        byte b4 = 3;
                        try {
                            vl6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            zm2[] zm2VarArr = vl6Var.f;
                            if (i2 < zm2VarArr.length) {
                                zm2VarArr[i2].setText("");
                                vl6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (wl6Var.getCurrentView() == xl6Var.e) {
                                    wl6Var.showNext();
                                    bm.W3(xl6Var.h, false, 1.0f, true, true);
                                }
                                vl6Var.f[0].requestFocus();
                                bm.D3(10.0f, vl6Var, new rl6(xl6Var, b4));
                                xl6Var.removeCallbacks(rl6Var);
                                xl6Var.postDelayed(rl6Var, 5000L);
                                xl6Var.S = true;
                            }
                        }
                    } else if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751159, null));
                    } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751156, null));
                    } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        ko6Var.L1(0, true, null, true);
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, "FloodWait"));
                    } else {
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error.text);
                    }
                    if (vl6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            zm2[] zm2VarArr2 = vl6Var.f;
                            if (i3 < zm2VarArr2.length) {
                                zm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                zm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    vl6Var.e = false;
                }
                xl6Var.G = null;
                break;
            default:
                xl6Var.F = false;
                ko6 ko6Var2 = xl6Var.a0;
                ko6Var2.M1(false, true);
                if (tL_error != null) {
                    ko6Var2.A1(hi6.M0(2131745710, null), tL_error.text);
                    break;
                } else {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.c0(password, true)) {
                        dk.u0(ko6Var2.getParentActivity(), hi6.M0(2131743378, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", xl6Var.M);
                        bundle2.putString("phoneHash", xl6Var.N);
                        bundle2.putString("code", str);
                        xl6Var.n(new Runnable() { // from class: tl6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                xl6 xl6Var2 = xl6Var;
                                switch (b42) {
                                    case 0:
                                        xl6Var2.a0.L1(5, true, bundle22, false);
                                        break;
                                    default:
                                        xl6Var2.a0.L1(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ql6(xl6 xl6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = xl6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
