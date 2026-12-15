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
public final /* synthetic */ class an6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ an6(mn6 mn6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = mn6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final mn6 mn6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                bm.f3(new Runnable() { // from class: cn6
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
                        final mn6 mn6Var2 = mn6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = mn6Var2.i0;
                                io6 io6Var = mn6Var2.v0;
                                mn6Var2.x(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    mn6Var2.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        mn6Var2.g0 = false;
                                        io6Var.M1(false, true);
                                        if ((b5 == 3 && ((i3 = mn6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = mn6Var2.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = mn6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            mn6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            ov7.e().a(mn6Var2, ov7.l4);
                                        } else if (b5 == 2) {
                                            bm.B3(true);
                                            ov7.e().a(mn6Var2, ov7.l4);
                                        } else if (b5 == 3) {
                                            bm.A3(true);
                                            ov7.e().a(mn6Var2, ov7.m4);
                                            bm.f3(new cp3((byte) 29));
                                        }
                                        mn6Var2.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                mn6Var2.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                mn6Var2.c(true);
                                                io6Var.L1(0, true, null, true);
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                                            } else {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = mn6Var2.f;
                                                zm2[] zm2VarArr = lm2Var.f;
                                                if (i5 >= zm2VarArr.length) {
                                                    lm2Var.e = false;
                                                    zm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    zm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) io6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new an6(mn6Var2, tL_auth_signIn2, b4), 10);
                                        mn6Var2.t();
                                        mn6Var2.s();
                                    }
                                } else {
                                    mn6Var2.g0 = false;
                                    io6Var.M1(false, true);
                                    mn6Var2.t();
                                    mn6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            io6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", mn6Var2.d);
                                        bundle.putString("phoneHash", mn6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        mn6Var2.o(new Runnable() { // from class: fn6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle2 = bundle;
                                                mn6 mn6Var3 = mn6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        mn6Var3.v0.L1(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        mn6Var3.v0.L1(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        mn6Var2.o(new x76(mn6Var2, tLObject2, (byte) 25));
                                    }
                                }
                                if (b5 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    break;
                                }
                                break;
                            default:
                                mn6Var2.g0 = false;
                                io6 io6Var2 = mn6Var2.v0;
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
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", mn6Var2.d);
                                        bundle2.putString("phoneHash", mn6Var2.c);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        mn6Var2.o(new Runnable() { // from class: fn6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                mn6 mn6Var3 = mn6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        mn6Var3.v0.L1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        mn6Var3.v0.L1(6, true, bundle22, false);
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
                final mn6 mn6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                bm.f3(new Runnable() { // from class: cn6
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
                        final mn6 mn6Var22 = mn6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = mn6Var22.i0;
                                io6 io6Var = mn6Var22.v0;
                                mn6Var22.x(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    mn6Var22.h0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        mn6Var22.g0 = false;
                                        io6Var.M1(false, true);
                                        if ((b5 == 3 && ((i3 = mn6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = mn6Var22.j0) == 4 || i2 == 3)) || (b5 == 4 && ((i = mn6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            mn6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            ov7.e().a(mn6Var22, ov7.l4);
                                        } else if (b5 == 2) {
                                            bm.B3(true);
                                            ov7.e().a(mn6Var22, ov7.l4);
                                        } else if (b5 == 3) {
                                            bm.A3(true);
                                            ov7.e().a(mn6Var22, ov7.m4);
                                            bm.f3(new cp3((byte) 29));
                                        }
                                        mn6Var22.f0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                mn6Var22.w();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                mn6Var22.c(true);
                                                io6Var.L1(0, true, null, true);
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                                            } else {
                                                io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                lm2 lm2Var = mn6Var22.f;
                                                zm2[] zm2VarArr = lm2Var.f;
                                                if (i5 >= zm2VarArr.length) {
                                                    lm2Var.e = false;
                                                    zm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    zm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) io6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new an6(mn6Var22, tL_auth_signIn22, b4), 10);
                                        mn6Var22.t();
                                        mn6Var22.s();
                                    }
                                } else {
                                    mn6Var22.g0 = false;
                                    io6Var.M1(false, true);
                                    mn6Var22.t();
                                    mn6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            io6Var.u0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", mn6Var22.d);
                                        bundle.putString("phoneHash", mn6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        mn6Var22.o(new Runnable() { // from class: fn6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle;
                                                mn6 mn6Var3 = mn6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        mn6Var3.v0.L1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        mn6Var3.v0.L1(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        mn6Var22.o(new x76(mn6Var22, tLObject2, (byte) 25));
                                    }
                                }
                                if (b5 == 3) {
                                    bm.U();
                                    bm.A3(false);
                                    break;
                                }
                                break;
                            default:
                                mn6Var22.g0 = false;
                                io6 io6Var2 = mn6Var22.v0;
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
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", mn6Var22.d);
                                        bundle2.putString("phoneHash", mn6Var22.c);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        mn6Var22.o(new Runnable() { // from class: fn6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                mn6 mn6Var3 = mn6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        mn6Var3.v0.L1(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        mn6Var3.v0.L1(6, true, bundle22, false);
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
