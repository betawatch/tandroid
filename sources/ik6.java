// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ ik6(uk6 uk6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = uk6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final uk6 uk6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                ol.d3(new Runnable() { // from class: kk6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final uk6 uk6Var2 = uk6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = uk6Var2.i0;
                                rl6 rl6Var = uk6Var2.v0;
                                uk6Var2.y(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    uk6Var2.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        uk6Var2.g0 = false;
                                        rl6Var.K1(false, true);
                                        if ((b5 == 3 && ((i3 = uk6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = uk6Var2.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = uk6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            uk6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            ds7.e().a(uk6Var2, ds7.j4);
                                        } else if (b5 == 2) {
                                            ol.z3(true);
                                            ds7.e().a(uk6Var2, ds7.j4);
                                        } else if (b5 == 3) {
                                            ol.y3(true);
                                            ds7.e().a(uk6Var2, ds7.k4);
                                            ol.d3(new go3((byte) 29));
                                        }
                                        uk6Var2.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                uk6Var2.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                uk6Var2.c(true);
                                                rl6Var.J1(0, true, null, true);
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                                            } else {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ql2 ql2Var = uk6Var2.f;
                                                em2[] em2VarArr = ql2Var.f;
                                                if (i5 >= em2VarArr.length) {
                                                    ql2Var.e = false;
                                                    em2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    em2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) rl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ik6(uk6Var2, tL_auth_signIn2, b4), 10);
                                        uk6Var2.t();
                                        uk6Var2.s();
                                    }
                                } else {
                                    uk6Var2.g0 = false;
                                    rl6Var.K1(false, true);
                                    uk6Var2.t();
                                    uk6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rl6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", uk6Var2.d);
                                        bundle.putString("phoneHash", uk6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        uk6Var2.o(new Runnable() { // from class: nk6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle2 = bundle;
                                                uk6 uk6Var3 = uk6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        uk6Var3.v0.J1(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        uk6Var3.v0.J1(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        uk6Var2.o(new w96(uk6Var2, tLObject2, (byte) 20));
                                    }
                                }
                                if (b5 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    break;
                                }
                                break;
                            default:
                                uk6Var2.g0 = false;
                                rl6 rl6Var2 = uk6Var2.v0;
                                rl6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(rl6Var2.getParentActivity(), of6.M0(2131743461, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", uk6Var2.d);
                                        bundle2.putString("phoneHash", uk6Var2.c);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        uk6Var2.o(new Runnable() { // from class: nk6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                uk6 uk6Var3 = uk6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        uk6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        uk6Var3.v0.J1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final uk6 uk6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                ol.d3(new Runnable() { // from class: kk6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final uk6 uk6Var22 = uk6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = uk6Var22.i0;
                                rl6 rl6Var = uk6Var22.v0;
                                uk6Var22.y(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    uk6Var22.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        uk6Var22.g0 = false;
                                        rl6Var.K1(false, true);
                                        if ((b5 == 3 && ((i3 = uk6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = uk6Var22.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = uk6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            uk6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            ds7.e().a(uk6Var22, ds7.j4);
                                        } else if (b5 == 2) {
                                            ol.z3(true);
                                            ds7.e().a(uk6Var22, ds7.j4);
                                        } else if (b5 == 3) {
                                            ol.y3(true);
                                            ds7.e().a(uk6Var22, ds7.k4);
                                            ol.d3(new go3((byte) 29));
                                        }
                                        uk6Var22.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                uk6Var22.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                uk6Var22.c(true);
                                                rl6Var.J1(0, true, null, true);
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                                            } else {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ql2 ql2Var = uk6Var22.f;
                                                em2[] em2VarArr = ql2Var.f;
                                                if (i5 >= em2VarArr.length) {
                                                    ql2Var.e = false;
                                                    em2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    em2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) rl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ik6(uk6Var22, tL_auth_signIn22, b4), 10);
                                        uk6Var22.t();
                                        uk6Var22.s();
                                    }
                                } else {
                                    uk6Var22.g0 = false;
                                    rl6Var.K1(false, true);
                                    uk6Var22.t();
                                    uk6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rl6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", uk6Var22.d);
                                        bundle.putString("phoneHash", uk6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        uk6Var22.o(new Runnable() { // from class: nk6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle;
                                                uk6 uk6Var3 = uk6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        uk6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        uk6Var3.v0.J1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        uk6Var22.o(new w96(uk6Var22, tLObject2, (byte) 20));
                                    }
                                }
                                if (b5 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    break;
                                }
                                break;
                            default:
                                uk6Var22.g0 = false;
                                rl6 rl6Var2 = uk6Var22.v0;
                                rl6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(rl6Var2.getParentActivity(), of6.M0(2131743461, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", uk6Var22.d);
                                        bundle2.putString("phoneHash", uk6Var22.c);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        uk6Var22.o(new Runnable() { // from class: nk6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                uk6 uk6Var3 = uk6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        uk6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        uk6Var3.v0.J1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
        }
    }
}
