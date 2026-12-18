// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ur6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ rr6(ur6 ur6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ur6Var;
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
        ur6 ur6Var = this.b;
        switch (b) {
            case 0:
                ut6 ut6Var = ur6Var.e0;
                ur6Var.Q = false;
                ur6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751064, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, null));
                                        break;
                                    }
                                } else {
                                    ur6Var.c(true);
                                    ut6Var.S1(0, true, null, true);
                                    ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                                    break;
                                }
                            } else {
                                ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748868, null));
                                break;
                            }
                        } else {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, null));
                            break;
                        }
                    }
                } else {
                    ur6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ur6Var.a0 = tL_auth_sentCode;
                    ut6Var.y1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                ut6 ut6Var2 = ur6Var.e0;
                ur6Var.V = false;
                if (tL_error == null) {
                    ut6Var2.y1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748864, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748868, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ur6Var.c(true);
                            ut6Var2.S1(0, true, null, true);
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, null));
                        } else if (tL_error.code != -1000) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751064, null) + "\n" + tL_error.text);
                        }
                    }
                }
                ut6Var2.G1(false, true);
                break;
        }
    }

    public /* synthetic */ rr6(ur6 ur6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ur6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
