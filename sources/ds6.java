// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLMethod_auth_resetLoginEmail d;

    public /* synthetic */ ds6(ns6 ns6Var, Bundle bundle, TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = ns6Var;
        this.c = bundle;
        this.d = tLMethod_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ns6 ns6Var = this.b;
                final Bundle bundle = this.c;
                final TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = this.d;
                cn.g3(new Runnable() { // from class: hs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail2 = tLMethod_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        ns6 ns6Var2 = ns6Var;
                        switch (b2) {
                            case 0:
                                bv6 bv6Var = ns6Var2.d0;
                                if (bv6Var.getParentActivity() != null) {
                                    ns6Var2.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) bv6Var).currentAccount;
                                                    el.c0(i, tL_error2, bv6Var, tLMethod_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    bv6Var.a2(0, true, null, true);
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ns6Var2.getContext());
                                                String M0 = uo6.M0(2131748368, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = cn.W2(uo6.a0(null, null, 2131748369, uo6.a(an8.g().f("+" + ns6Var2.P))));
                                                y50.v(null, 2131747396, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        bv6Var.F1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bv6 bv6Var2 = ns6Var2.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) bv6Var2).currentAccount;
                                            el.c0(i2, tL_error2, bv6Var2, tLMethod_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            bv6Var2.a2(0, true, null, true);
                                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ns6Var2.H.getString("emailPattern");
                                        ns6Var2.y = true;
                                    }
                                    bv6Var2.F1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ns6 ns6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail2 = this.d;
                cn.g3(new Runnable() { // from class: hs6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail22 = tLMethod_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        ns6 ns6Var22 = ns6Var2;
                        switch (b22) {
                            case 0:
                                bv6 bv6Var = ns6Var22.d0;
                                if (bv6Var.getParentActivity() != null) {
                                    ns6Var22.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) bv6Var).currentAccount;
                                                    el.c0(i, tL_error2, bv6Var, tLMethod_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    bv6Var.a2(0, true, null, true);
                                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ns6Var22.getContext());
                                                String M0 = uo6.M0(2131748368, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = cn.W2(uo6.a0(null, null, 2131748369, uo6.a(an8.g().f("+" + ns6Var22.P))));
                                                y50.v(null, 2131747396, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        bv6Var.F1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bv6 bv6Var2 = ns6Var22.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) bv6Var2).currentAccount;
                                            el.c0(i2, tL_error2, bv6Var2, tLMethod_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            bv6Var2.a2(0, true, null, true);
                                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ns6Var22.H.getString("emailPattern");
                                        ns6Var22.y = true;
                                    }
                                    bv6Var2.F1(bundle22, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
