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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ rg6(xg6 xg6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = xg6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final xg6 xg6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                gl.d3(new Runnable() { // from class: tg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xg6 xg6Var2 = xg6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = xg6Var2.a;
                                l7 l7Var = xg6Var2.c;
                                vi6 vi6Var = xg6Var2.b0;
                                vi6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        xg6Var2.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                xg6Var2.r(false);
                                                l7Var.post(new vg6(xg6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                xg6Var2.c(true);
                                                vi6Var.I1(0, true, null, true);
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                                            } else {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) vi6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new rg6(xg6Var2, tL_auth_signIn2, b3), 10);
                                        xg6Var2.q();
                                    }
                                } else {
                                    xg6Var2.S = false;
                                    vi6Var.J1(false, true);
                                    xg6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vi6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", xg6Var2.H);
                                        bundle.putString("phoneHash", xg6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        vi6Var.I1(5, true, bundle, false);
                                    } else {
                                        vi6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    gl.U();
                                    gl.y3(false);
                                    break;
                                }
                                break;
                            default:
                                xg6Var2.S = false;
                                vi6 vi6Var2 = xg6Var2.b0;
                                vi6Var2.J1(false, true);
                                if (tL_error2 != null) {
                                    vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.Z(password, true)) {
                                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", xg6Var2.H);
                                        bundle2.putString("phoneHash", xg6Var2.I);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        vi6Var2.I1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final xg6 xg6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                gl.d3(new Runnable() { // from class: tg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xg6 xg6Var22 = xg6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = xg6Var22.a;
                                l7 l7Var = xg6Var22.c;
                                vi6 vi6Var = xg6Var22.b0;
                                vi6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        xg6Var22.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                xg6Var22.r(false);
                                                l7Var.post(new vg6(xg6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                xg6Var22.c(true);
                                                vi6Var.I1(0, true, null, true);
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                                            } else {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) vi6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new rg6(xg6Var22, tL_auth_signIn22, b3), 10);
                                        xg6Var22.q();
                                    }
                                } else {
                                    xg6Var22.S = false;
                                    vi6Var.J1(false, true);
                                    xg6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vi6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", xg6Var22.H);
                                        bundle.putString("phoneHash", xg6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        vi6Var.I1(5, true, bundle, false);
                                    } else {
                                        vi6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    gl.U();
                                    gl.y3(false);
                                    break;
                                }
                                break;
                            default:
                                xg6Var22.S = false;
                                vi6 vi6Var2 = xg6Var22.b0;
                                vi6Var2.J1(false, true);
                                if (tL_error2 != null) {
                                    vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.Z(password, true)) {
                                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", xg6Var22.H);
                                        bundle2.putString("phoneHash", xg6Var22.I);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        vi6Var2.I1(6, true, bundle2, false);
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
