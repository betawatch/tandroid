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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ em6(km6 km6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = km6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final km6 km6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                bm.f3(new Runnable() { // from class: gm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        km6 km6Var2 = km6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = km6Var2.a;
                                n7 n7Var = km6Var2.c;
                                io6 io6Var = km6Var2.b0;
                                io6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        km6Var2.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                km6Var2.r(false);
                                                n7Var.post(new im6(km6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                km6Var2.c(true);
                                                io6Var.L1(0, true, null, true);
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                                            } else {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) io6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new em6(km6Var2, tL_auth_signIn2, b3), 10);
                                        km6Var2.q();
                                    }
                                } else {
                                    km6Var2.S = false;
                                    io6Var.M1(false, true);
                                    km6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            io6Var.u0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", km6Var2.H);
                                        bundle.putString("phoneHash", km6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        io6Var.L1(5, true, bundle, false);
                                    } else {
                                        io6Var.D1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    break;
                                }
                                break;
                            default:
                                km6Var2.S = false;
                                io6 io6Var2 = km6Var2.b0;
                                io6Var2.M1(false, true);
                                if (tL_error2 != null) {
                                    io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(io6Var2.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", km6Var2.H);
                                        bundle2.putString("phoneHash", km6Var2.I);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        io6Var2.L1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final km6 km6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                bm.f3(new Runnable() { // from class: gm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        km6 km6Var22 = km6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = km6Var22.a;
                                n7 n7Var = km6Var22.c;
                                io6 io6Var = km6Var22.b0;
                                io6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        km6Var22.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                km6Var22.r(false);
                                                n7Var.post(new im6(km6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                km6Var22.c(true);
                                                io6Var.L1(0, true, null, true);
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                                            } else {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) io6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new em6(km6Var22, tL_auth_signIn22, b3), 10);
                                        km6Var22.q();
                                    }
                                } else {
                                    km6Var22.S = false;
                                    io6Var.M1(false, true);
                                    km6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            io6Var.u0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", km6Var22.H);
                                        bundle.putString("phoneHash", km6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        io6Var.L1(5, true, bundle, false);
                                    } else {
                                        io6Var.D1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    break;
                                }
                                break;
                            default:
                                km6Var22.S = false;
                                io6 io6Var2 = km6Var22.b0;
                                io6Var2.M1(false, true);
                                if (tL_error2 != null) {
                                    io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.c0(password, true)) {
                                        dk.u0(io6Var2.getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", km6Var22.H);
                                        bundle2.putString("phoneHash", km6Var22.I);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        io6Var2.L1(6, true, bundle2, false);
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
