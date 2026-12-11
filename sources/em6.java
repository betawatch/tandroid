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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ em6(qm6 qm6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = qm6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final qm6 qm6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                am.f3(new Runnable() { // from class: gm6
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
                        final qm6 qm6Var2 = qm6Var;
                        final byte b3 = 1;
                        final byte b4 = 0;
                        switch (b2) {
                            case 0:
                                byte b5 = qm6Var2.i0;
                                nn6 nn6Var = qm6Var2.v0;
                                qm6Var2.x(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    qm6Var2.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        qm6Var2.g0 = false;
                                        nn6Var.M1(false, true);
                                        if ((b5 == 3 && ((i3 = qm6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = qm6Var2.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = qm6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            qm6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            ru7.e().a(qm6Var2, ru7.l4);
                                        } else if (b5 == 2) {
                                            am.B3(true);
                                            ru7.e().a(qm6Var2, ru7.l4);
                                        } else if (b5 == 3) {
                                            am.A3(true);
                                            ru7.e().a(qm6Var2, ru7.m4);
                                            am.f3(new km6((byte) 0));
                                        }
                                        qm6Var2.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                qm6Var2.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                qm6Var2.c(true);
                                                nn6Var.L1(0, true, null, true);
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                                            } else {
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                zl2 zl2Var = qm6Var2.f;
                                                nm2[] nm2VarArr = zl2Var.f;
                                                if (i5 >= nm2VarArr.length) {
                                                    zl2Var.e = false;
                                                    nm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    nm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) nn6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new em6(qm6Var2, tL_auth_signIn2, b3), 10);
                                        qm6Var2.t();
                                        qm6Var2.s();
                                    }
                                } else {
                                    qm6Var2.g0 = false;
                                    nn6Var.M1(false, true);
                                    qm6Var2.t();
                                    qm6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            nn6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", qm6Var2.d);
                                        bundle.putString("phoneHash", qm6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        qm6Var2.o(new Runnable() { // from class: jm6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle2 = bundle;
                                                qm6 qm6Var3 = qm6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        qm6Var3.v0.L1(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        qm6Var3.v0.L1(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        qm6Var2.o(new b76(qm6Var2, tLObject2, (byte) 26));
                                    }
                                }
                                if (b5 == 3) {
                                    am.U();
                                    am.A3(false);
                                    break;
                                }
                                break;
                            default:
                                qm6Var2.g0 = false;
                                nn6 nn6Var2 = qm6Var2.v0;
                                nn6Var2.M1(false, true);
                                if (tL_error2 != null) {
                                    nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        ck.u0(nn6Var2.getParentActivity(), jh6.M0(2131743394, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", qm6Var2.d);
                                        bundle2.putString("phoneHash", qm6Var2.c);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        qm6Var2.o(new Runnable() { // from class: jm6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle2;
                                                qm6 qm6Var3 = qm6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        qm6Var3.v0.L1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        qm6Var3.v0.L1(6, true, bundle22, false);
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
                final qm6 qm6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                am.f3(new Runnable() { // from class: gm6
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
                        final qm6 qm6Var22 = qm6Var2;
                        final byte b3 = 1;
                        final byte b4 = 0;
                        switch (b22) {
                            case 0:
                                byte b5 = qm6Var22.i0;
                                nn6 nn6Var = qm6Var22.v0;
                                qm6Var22.x(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    qm6Var22.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        qm6Var22.g0 = false;
                                        nn6Var.M1(false, true);
                                        if ((b5 == 3 && ((i3 = qm6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = qm6Var22.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = qm6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            qm6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            ru7.e().a(qm6Var22, ru7.l4);
                                        } else if (b5 == 2) {
                                            am.B3(true);
                                            ru7.e().a(qm6Var22, ru7.l4);
                                        } else if (b5 == 3) {
                                            am.A3(true);
                                            ru7.e().a(qm6Var22, ru7.m4);
                                            am.f3(new km6((byte) 0));
                                        }
                                        qm6Var22.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                qm6Var22.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                qm6Var22.c(true);
                                                nn6Var.L1(0, true, null, true);
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                                            } else {
                                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                zl2 zl2Var = qm6Var22.f;
                                                nm2[] nm2VarArr = zl2Var.f;
                                                if (i5 >= nm2VarArr.length) {
                                                    zl2Var.e = false;
                                                    nm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    nm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) nn6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new em6(qm6Var22, tL_auth_signIn22, b3), 10);
                                        qm6Var22.t();
                                        qm6Var22.s();
                                    }
                                } else {
                                    qm6Var22.g0 = false;
                                    nn6Var.M1(false, true);
                                    qm6Var22.t();
                                    qm6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            nn6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", qm6Var22.d);
                                        bundle.putString("phoneHash", qm6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        qm6Var22.o(new Runnable() { // from class: jm6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle;
                                                qm6 qm6Var3 = qm6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        qm6Var3.v0.L1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        qm6Var3.v0.L1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        qm6Var22.o(new b76(qm6Var22, tLObject2, (byte) 26));
                                    }
                                }
                                if (b5 == 3) {
                                    am.U();
                                    am.A3(false);
                                    break;
                                }
                                break;
                            default:
                                qm6Var22.g0 = false;
                                nn6 nn6Var2 = qm6Var22.v0;
                                nn6Var2.M1(false, true);
                                if (tL_error2 != null) {
                                    nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        ck.u0(nn6Var2.getParentActivity(), jh6.M0(2131743394, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", qm6Var22.d);
                                        bundle2.putString("phoneHash", qm6Var22.c);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        qm6Var22.o(new Runnable() { // from class: jm6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle2;
                                                qm6 qm6Var3 = qm6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        qm6Var3.v0.L1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        qm6Var3.v0.L1(6, true, bundle22, false);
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
