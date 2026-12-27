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
public final /* synthetic */ class mt6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au6 b;
    public final /* synthetic */ pvc c;

    public /* synthetic */ mt6(au6 au6Var, pvc pvcVar, byte b) {
        this.a = b;
        this.b = au6Var;
        this.c = pvcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final au6 au6Var = this.b;
                final pvc pvcVar = this.c;
                an.h3(new Runnable() { // from class: qt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        pvc pvcVar2 = pvcVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final au6 au6Var2 = au6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = au6Var2.l0;
                                vu6 vu6Var = au6Var2.y0;
                                au6Var2.y(false);
                                byte b6 = 2;
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    au6Var2.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        au6Var2.j0 = false;
                                        vu6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = au6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = au6Var2.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = au6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            au6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            q28.e().a(au6Var2, q28.p4);
                                        } else if (b5 == 2) {
                                            an.D3(true);
                                            q28.e().a(au6Var2, q28.p4);
                                        } else if (b5 == 3) {
                                            an.C3(true);
                                            q28.e().a(au6Var2, q28.q4);
                                            an.h3(new wt3((byte) 27));
                                        }
                                        au6Var2.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                au6Var2.x();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                au6Var2.c(true);
                                                vu6Var.a2(0, true, null, true);
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                io2 io2Var = au6Var2.f;
                                                vo2[] vo2VarArr = io2Var.f;
                                                if (i5 >= vo2VarArr.length) {
                                                    io2Var.e = false;
                                                    vo2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    vo2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        hrc hrcVar = new hrc();
                                        i4 = ((e) vu6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(hrcVar, new mt6(au6Var2, pvcVar2, b4), 10);
                                        au6Var2.t();
                                        au6Var2.s();
                                    }
                                } else {
                                    au6Var2.j0 = false;
                                    vu6Var.b2(false, true);
                                    au6Var2.t();
                                    au6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vu6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", au6Var2.d);
                                        bundle.putString("phoneHash", au6Var2.c);
                                        bundle.putString("code", pvcVar2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", pvcVar2.auto_code_entry);
                                        au6Var2.o(new Runnable() { // from class: ut6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle2 = bundle;
                                                au6 au6Var3 = au6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        au6Var3.y0.a2(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        au6Var3.y0.a2(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        au6Var2.o(new bt6(au6Var2, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    an.U();
                                    an.C3(false);
                                    break;
                                }
                                break;
                            default:
                                au6Var2.j0 = false;
                                vu6 vu6Var2 = au6Var2.y0;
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
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", au6Var2.d);
                                        bundle2.putString("phoneHash", au6Var2.c);
                                        bundle2.putString("code", pvcVar2.phone_code);
                                        au6Var2.o(new Runnable() { // from class: ut6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                au6 au6Var3 = au6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        au6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        au6Var3.y0.a2(6, true, bundle22, false);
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
                final au6 au6Var2 = this.b;
                final pvc pvcVar2 = this.c;
                an.h3(new Runnable() { // from class: qt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        pvc pvcVar22 = pvcVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final au6 au6Var22 = au6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = au6Var22.l0;
                                vu6 vu6Var = au6Var22.y0;
                                au6Var22.y(false);
                                byte b6 = 2;
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    au6Var22.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        au6Var22.j0 = false;
                                        vu6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = au6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = au6Var22.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = au6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            au6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            q28.e().a(au6Var22, q28.p4);
                                        } else if (b5 == 2) {
                                            an.D3(true);
                                            q28.e().a(au6Var22, q28.p4);
                                        } else if (b5 == 3) {
                                            an.C3(true);
                                            q28.e().a(au6Var22, q28.q4);
                                            an.h3(new wt3((byte) 27));
                                        }
                                        au6Var22.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                au6Var22.x();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                au6Var22.c(true);
                                                vu6Var.a2(0, true, null, true);
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                io2 io2Var = au6Var22.f;
                                                vo2[] vo2VarArr = io2Var.f;
                                                if (i5 >= vo2VarArr.length) {
                                                    io2Var.e = false;
                                                    vo2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    vo2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        hrc hrcVar = new hrc();
                                        i4 = ((e) vu6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(hrcVar, new mt6(au6Var22, pvcVar22, b4), 10);
                                        au6Var22.t();
                                        au6Var22.s();
                                    }
                                } else {
                                    au6Var22.j0 = false;
                                    vu6Var.b2(false, true);
                                    au6Var22.t();
                                    au6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vu6Var.y0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", au6Var22.d);
                                        bundle.putString("phoneHash", au6Var22.c);
                                        bundle.putString("code", pvcVar22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", pvcVar22.auto_code_entry);
                                        au6Var22.o(new Runnable() { // from class: ut6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle22 = bundle;
                                                au6 au6Var3 = au6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        au6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        au6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        au6Var22.o(new bt6(au6Var22, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    an.U();
                                    an.C3(false);
                                    break;
                                }
                                break;
                            default:
                                au6Var22.j0 = false;
                                vu6 vu6Var2 = au6Var22.y0;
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
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", au6Var22.d);
                                        bundle2.putString("phoneHash", au6Var22.c);
                                        bundle2.putString("code", pvcVar22.phone_code);
                                        au6Var22.o(new Runnable() { // from class: ut6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                au6 au6Var3 = au6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        au6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        au6Var3.y0.a2(6, true, bundle22, false);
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
