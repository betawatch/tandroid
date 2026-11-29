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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ ii6(vi6 vi6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = vi6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final vi6 vi6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                hm.c3(new Runnable() { // from class: ki6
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
                        final vi6 vi6Var2 = vi6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = vi6Var2.i0;
                                rj6 rj6Var = vi6Var2.v0;
                                vi6Var2.y(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    vi6Var2.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        vi6Var2.g0 = false;
                                        rj6Var.K1(false, true);
                                        if ((b5 == 3 && ((i3 = vi6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = vi6Var2.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = vi6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            vi6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            op7.e().a(vi6Var2, op7.j4);
                                        } else if (b5 == 2) {
                                            hm.y3(true);
                                            op7.e().a(vi6Var2, op7.j4);
                                        } else if (b5 == 3) {
                                            hm.x3(true);
                                            op7.e().a(vi6Var2, op7.k4);
                                            hm.c3(new qn3((byte) 29));
                                        }
                                        vi6Var2.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                vi6Var2.x();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                vi6Var2.c(true);
                                                rj6Var.J1(0, true, null, true);
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                                            } else {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                il2 il2Var = vi6Var2.f;
                                                vl2[] vl2VarArr = il2Var.f;
                                                if (i5 >= vl2VarArr.length) {
                                                    il2Var.e = false;
                                                    vl2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    vl2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) rj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ii6(vi6Var2, tL_auth_signIn2, b4), 10);
                                        vi6Var2.t();
                                        vi6Var2.s();
                                    }
                                } else {
                                    vi6Var2.g0 = false;
                                    rj6Var.K1(false, true);
                                    vi6Var2.t();
                                    vi6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rj6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vi6Var2.d);
                                        bundle.putString("phoneHash", vi6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        vi6Var2.o(new Runnable() { // from class: ni6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle2 = bundle;
                                                vi6 vi6Var3 = vi6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        vi6Var3.v0.J1(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        vi6Var3.v0.J1(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        vi6Var2.o(new x56(vi6Var2, tLObject2, (byte) 21));
                                    }
                                }
                                if (b5 == 3) {
                                    hm.T();
                                    hm.x3(false);
                                    break;
                                }
                                break;
                            default:
                                vi6Var2.g0 = false;
                                rj6 rj6Var2 = vi6Var2.v0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", vi6Var2.d);
                                        bundle2.putString("phoneHash", vi6Var2.c);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        vi6Var2.o(new Runnable() { // from class: ni6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                vi6 vi6Var3 = vi6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        vi6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        vi6Var3.v0.J1(6, true, bundle22, false);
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
                final vi6 vi6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                hm.c3(new Runnable() { // from class: ki6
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
                        final vi6 vi6Var22 = vi6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = vi6Var22.i0;
                                rj6 rj6Var = vi6Var22.v0;
                                vi6Var22.y(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    vi6Var22.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        vi6Var22.g0 = false;
                                        rj6Var.K1(false, true);
                                        if ((b5 == 3 && ((i3 = vi6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = vi6Var22.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = vi6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            vi6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            op7.e().a(vi6Var22, op7.j4);
                                        } else if (b5 == 2) {
                                            hm.y3(true);
                                            op7.e().a(vi6Var22, op7.j4);
                                        } else if (b5 == 3) {
                                            hm.x3(true);
                                            op7.e().a(vi6Var22, op7.k4);
                                            hm.c3(new qn3((byte) 29));
                                        }
                                        vi6Var22.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                vi6Var22.x();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                vi6Var22.c(true);
                                                rj6Var.J1(0, true, null, true);
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                                            } else {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                il2 il2Var = vi6Var22.f;
                                                vl2[] vl2VarArr = il2Var.f;
                                                if (i5 >= vl2VarArr.length) {
                                                    il2Var.e = false;
                                                    vl2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    vl2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) rj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ii6(vi6Var22, tL_auth_signIn22, b4), 10);
                                        vi6Var22.t();
                                        vi6Var22.s();
                                    }
                                } else {
                                    vi6Var22.g0 = false;
                                    rj6Var.K1(false, true);
                                    vi6Var22.t();
                                    vi6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rj6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vi6Var22.d);
                                        bundle.putString("phoneHash", vi6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        vi6Var22.o(new Runnable() { // from class: ni6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle;
                                                vi6 vi6Var3 = vi6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        vi6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        vi6Var3.v0.J1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        vi6Var22.o(new x56(vi6Var22, tLObject2, (byte) 21));
                                    }
                                }
                                if (b5 == 3) {
                                    hm.T();
                                    hm.x3(false);
                                    break;
                                }
                                break;
                            default:
                                vi6Var22.g0 = false;
                                rj6 rj6Var2 = vi6Var22.v0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", vi6Var22.d);
                                        bundle2.putString("phoneHash", vi6Var22.c);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        vi6Var22.o(new Runnable() { // from class: ni6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                vi6 vi6Var3 = vi6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        vi6Var3.v0.J1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        vi6Var3.v0.J1(6, true, bundle22, false);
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
