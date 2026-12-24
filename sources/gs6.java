// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLMethod_auth_resetLoginEmail d;

    public /* synthetic */ gs6(ps6 ps6Var, Bundle bundle, TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = ps6Var;
        this.c = bundle;
        this.d = tLMethod_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ps6 ps6Var = this.b;
                final Bundle bundle = this.c;
                final TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = this.d;
                cn.g3(new Runnable() { // from class: js6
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
                        ps6 ps6Var2 = ps6Var;
                        switch (b2) {
                            case 0:
                                ev6 ev6Var = ps6Var2.d0;
                                if (ev6Var.getParentActivity() != null) {
                                    ps6Var2.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) ev6Var).currentAccount;
                                                    el.c0(i, tL_error2, ev6Var, tLMethod_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    ev6Var.a2(0, true, null, true);
                                                    ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ps6Var2.getContext());
                                                String M0 = xo6.M0(2131748365, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = cn.W2(xo6.a0(null, null, 2131748366, xo6.a(ao8.g().f("+" + ps6Var2.P))));
                                                y50.v(null, 2131747393, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        ev6Var.F1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ev6 ev6Var2 = ps6Var2.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) ev6Var2).currentAccount;
                                            el.c0(i2, tL_error2, ev6Var2, tLMethod_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            ev6Var2.a2(0, true, null, true);
                                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ps6Var2.H.getString("emailPattern");
                                        ps6Var2.y = true;
                                    }
                                    ev6Var2.F1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ps6 ps6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail2 = this.d;
                cn.g3(new Runnable() { // from class: js6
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
                        ps6 ps6Var22 = ps6Var2;
                        switch (b22) {
                            case 0:
                                ev6 ev6Var = ps6Var22.d0;
                                if (ev6Var.getParentActivity() != null) {
                                    ps6Var22.c0 = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) ev6Var).currentAccount;
                                                    el.c0(i, tL_error2, ev6Var, tLMethod_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    ev6Var.a2(0, true, null, true);
                                                    ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ps6Var22.getContext());
                                                String M0 = xo6.M0(2131748365, null);
                                                ef efVar = alertDialog$Builder.a;
                                                efVar.V = M0;
                                                efVar.X = cn.W2(xo6.a0(null, null, 2131748366, xo6.a(ao8.g().f("+" + ps6Var22.P))));
                                                y50.v(null, 2131747393, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        ev6Var.F1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ev6 ev6Var2 = ps6Var22.d0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) ev6Var2).currentAccount;
                                            el.c0(i2, tL_error2, ev6Var2, tLMethod_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            ev6Var2.a2(0, true, null, true);
                                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ps6Var22.H.getString("emailPattern");
                                        ps6Var22.y = true;
                                    }
                                    ev6Var2.F1(bundle22, tL_auth_sentCode, true);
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
