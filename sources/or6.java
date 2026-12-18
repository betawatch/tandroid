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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ or6(ur6 ur6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = ur6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ur6 ur6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                cm.f3(new Runnable() { // from class: qr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ur6 ur6Var2 = ur6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = ur6Var2.a;
                                n7 n7Var = ur6Var2.c;
                                ut6 ut6Var = ur6Var2.e0;
                                ut6Var.G1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        ur6Var2.V = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                ur6Var2.r(false);
                                                n7Var.post(new sr6(ur6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ur6Var2.c(true);
                                                ut6Var.S1(0, true, null, true);
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                                            } else {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) ut6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new or6(ur6Var2, tL_auth_signIn2, b3), 10);
                                        ur6Var2.q();
                                    }
                                } else {
                                    ur6Var2.V = false;
                                    ut6Var.T1(false, true);
                                    ur6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ut6Var.x0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ur6Var2.K);
                                        bundle.putString("phoneHash", ur6Var2.L);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        ut6Var.S1(5, true, bundle, false);
                                    } else {
                                        ut6Var.K1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    cm.U();
                                    cm.A3(false);
                                    break;
                                }
                                break;
                            default:
                                ur6Var2.V = false;
                                ut6 ut6Var2 = ur6Var2.e0;
                                ut6Var2.T1(false, true);
                                if (tL_error2 != null) {
                                    ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ur6Var2.K);
                                        bundle2.putString("phoneHash", ur6Var2.L);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        ut6Var2.S1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ur6 ur6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                cm.f3(new Runnable() { // from class: qr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ur6 ur6Var22 = ur6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = ur6Var22.a;
                                n7 n7Var = ur6Var22.c;
                                ut6 ut6Var = ur6Var22.e0;
                                ut6Var.G1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        ur6Var22.V = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                ur6Var22.r(false);
                                                n7Var.post(new sr6(ur6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ur6Var22.c(true);
                                                ut6Var.S1(0, true, null, true);
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                                            } else {
                                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) ut6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new or6(ur6Var22, tL_auth_signIn22, b3), 10);
                                        ur6Var22.q();
                                    }
                                } else {
                                    ur6Var22.V = false;
                                    ut6Var.T1(false, true);
                                    ur6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ut6Var.x0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ur6Var22.K);
                                        bundle.putString("phoneHash", ur6Var22.L);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        ut6Var.S1(5, true, bundle, false);
                                    } else {
                                        ut6Var.K1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    cm.U();
                                    cm.A3(false);
                                    break;
                                }
                                break;
                            default:
                                ur6Var22.V = false;
                                ut6 ut6Var2 = ur6Var22.e0;
                                ut6Var2.T1(false, true);
                                if (tL_error2 != null) {
                                    ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ur6Var22.K);
                                        bundle2.putString("phoneHash", ur6Var22.L);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        ut6Var2.S1(6, true, bundle2, false);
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
