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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws6 b;
    public final /* synthetic */ pvc c;

    public /* synthetic */ qs6(ws6 ws6Var, pvc pvcVar, byte b) {
        this.a = b;
        this.b = ws6Var;
        this.c = pvcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ws6 ws6Var = this.b;
                final pvc pvcVar = this.c;
                an.h3(new Runnable() { // from class: rs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        pvc pvcVar2 = pvcVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ws6 ws6Var2 = ws6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = ws6Var2.a;
                                n7 n7Var = ws6Var2.c;
                                vu6 vu6Var = ws6Var2.e0;
                                vu6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        ws6Var2.V = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                ws6Var2.r(false);
                                                n7Var.post(new ts6(ws6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ws6Var2.c(true);
                                                vu6Var.a2(0, true, null, true);
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        hrc hrcVar = new hrc();
                                        i = ((e) vu6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(hrcVar, new qs6(ws6Var2, pvcVar2, b3), 10);
                                        ws6Var2.q();
                                    }
                                } else {
                                    ws6Var2.V = false;
                                    vu6Var.b2(false, true);
                                    ws6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vu6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ws6Var2.K);
                                        bundle.putString("phoneHash", ws6Var2.L);
                                        bundle.putString("code", pvcVar2.phone_code);
                                        vu6Var.a2(5, true, bundle, false);
                                    } else {
                                        vu6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    an.U();
                                    an.C3(false);
                                    break;
                                }
                                break;
                            default:
                                ws6Var2.V = false;
                                vu6 vu6Var2 = ws6Var2.e0;
                                vu6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    vu6Var2.P1(oo6.M0(2131745632, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(vu6Var2.getParentActivity(), oo6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ws6Var2.K);
                                        bundle2.putString("phoneHash", ws6Var2.L);
                                        bundle2.putString("code", pvcVar2.phone_code);
                                        vu6Var2.a2(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ws6 ws6Var2 = this.b;
                final pvc pvcVar2 = this.c;
                an.h3(new Runnable() { // from class: rs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        pvc pvcVar22 = pvcVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ws6 ws6Var22 = ws6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = ws6Var22.a;
                                n7 n7Var = ws6Var22.c;
                                vu6 vu6Var = ws6Var22.e0;
                                vu6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        ws6Var22.V = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                ws6Var22.r(false);
                                                n7Var.post(new ts6(ws6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ws6Var22.c(true);
                                                vu6Var.a2(0, true, null, true);
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        hrc hrcVar = new hrc();
                                        i = ((e) vu6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(hrcVar, new qs6(ws6Var22, pvcVar22, b3), 10);
                                        ws6Var22.q();
                                    }
                                } else {
                                    ws6Var22.V = false;
                                    vu6Var.b2(false, true);
                                    ws6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vu6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ws6Var22.K);
                                        bundle.putString("phoneHash", ws6Var22.L);
                                        bundle.putString("code", pvcVar22.phone_code);
                                        vu6Var.a2(5, true, bundle, false);
                                    } else {
                                        vu6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    an.U();
                                    an.C3(false);
                                    break;
                                }
                                break;
                            default:
                                ws6Var22.V = false;
                                vu6 vu6Var2 = ws6Var22.e0;
                                vu6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    vu6Var2.P1(oo6.M0(2131745632, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(password, true)) {
                                        dl.u0(vu6Var2.getParentActivity(), oo6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ws6Var22.K);
                                        bundle2.putString("phoneHash", ws6Var22.L);
                                        bundle2.putString("code", pvcVar22.phone_code);
                                        vu6Var2.a2(6, true, bundle2, false);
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
