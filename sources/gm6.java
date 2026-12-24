// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ gm6(nm6 nm6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = nm6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLRPC.TL_error tL_error = this.c;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                final nm6 nm6Var = this.b;
                lm6 lm6Var = nm6Var.a;
                cp6 cp6Var = nm6Var.a0;
                cp6Var.H1(false, true);
                if (tL_error == null) {
                    nm6Var.F = false;
                    cp6Var.U1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", nm6Var.J);
                    bundle.putString("ephone", nm6Var.K);
                    bundle.putString("phoneFormated", nm6Var.M);
                    bundle.putString("phoneHash", nm6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject;
                        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            cp6Var.v0 = tL_help_termsOfService;
                        }
                        nm6Var.n(new Runnable() { // from class: jm6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                nm6 nm6Var2 = nm6Var;
                                switch (b4) {
                                    case 0:
                                        nm6Var2.a0.T1(5, true, bundle2, false);
                                        break;
                                    default:
                                        nm6Var2.a0.T1(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        nm6Var.n(new sz5(nm6Var, tLObject, bundle, false, (byte) 27));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) cp6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new em6(nm6Var, str, b3), 10);
                } else {
                    nm6Var.F = false;
                    cp6Var.U1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751160, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                    } else if (tL_error.text.contains("CODE_EMPTY") || tL_error.text.contains("CODE_INVALID") || tL_error.text.contains("EMAIL_CODE_INVALID") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                        hm6 hm6Var = nm6Var.T;
                        mm6 mm6Var = nm6Var.R;
                        byte b4 = 3;
                        try {
                            lm6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            ym2[] ym2VarArr = lm6Var.f;
                            if (i2 < ym2VarArr.length) {
                                ym2VarArr[i2].setText("");
                                lm6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (mm6Var.getCurrentView() == nm6Var.e) {
                                    mm6Var.showNext();
                                    bm.X3(nm6Var.h, false, 1.0f, true, true);
                                }
                                lm6Var.f[0].requestFocus();
                                bm.E3(10.0f, lm6Var, new hm6(nm6Var, b4));
                                nm6Var.removeCallbacks(hm6Var);
                                nm6Var.postDelayed(hm6Var, 5000L);
                                nm6Var.S = true;
                            }
                        }
                    } else if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751156, null));
                    } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751153, null));
                    } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        cp6Var.T1(0, true, null, true);
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                    } else {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, "ErrorOccurred") + "\n" + tL_error.text);
                    }
                    if (lm6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            ym2[] ym2VarArr2 = lm6Var.f;
                            if (i3 < ym2VarArr2.length) {
                                ym2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                ym2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    lm6Var.e = false;
                }
                nm6Var.G = null;
                break;
            default:
                final nm6 nm6Var2 = this.b;
                nm6Var2.F = false;
                cp6 cp6Var2 = nm6Var2.a0;
                cp6Var2.U1(false, true);
                if (tL_error != null) {
                    cp6Var2.I1(wi6.M0(2131745660, null), tL_error.text);
                    break;
                } else {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        dk.u0(cp6Var2.getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", nm6Var2.M);
                        bundle2.putString("phoneHash", nm6Var2.N);
                        bundle2.putString("code", str);
                        nm6Var2.n(new Runnable() { // from class: jm6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                nm6 nm6Var22 = nm6Var2;
                                switch (b42) {
                                    case 0:
                                        nm6Var22.a0.T1(5, true, bundle22, false);
                                        break;
                                    default:
                                        nm6Var22.a0.T1(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ gm6(nm6 nm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = nm6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
