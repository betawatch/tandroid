// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ft6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ dt6(ft6 ft6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ft6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        TLRPC.TL_error tL_error = this.c;
        ft6 ft6Var = this.b;
        switch (b) {
            case 0:
                ev6 ev6Var = ft6Var.e0;
                ft6Var.Q = false;
                ft6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    ft6Var.c(true);
                                    ev6Var.a2(0, true, null, true);
                                    ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, null));
                                break;
                            }
                        } else {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, null));
                            break;
                        }
                    }
                } else {
                    ft6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ft6Var.a0 = tL_auth_sentCode;
                    ev6Var.F1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                ev6 ev6Var2 = ft6Var.e0;
                ft6Var.V = false;
                if (tL_error == null) {
                    ev6Var2.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ft6Var.c(true);
                            ev6Var2.a2(0, true, null, true);
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, null));
                        } else if (tL_error.code != -1000) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, null) + "\n" + tL_error.text);
                        }
                    }
                }
                ev6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ dt6(ft6 ft6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ft6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
