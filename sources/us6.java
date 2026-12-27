// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ws6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ us6(ws6 ws6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ws6Var;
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
        ws6 ws6Var = this.b;
        switch (b) {
            case 0:
                vu6 vu6Var = ws6Var.e0;
                ws6Var.Q = false;
                ws6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    ws6Var.c(true);
                                    vu6Var.a2(0, true, null, true);
                                    vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    ws6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ws6Var.a0 = tL_auth_sentCode;
                    vu6Var.F1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                vu6 vu6Var2 = ws6Var.e0;
                ws6Var.V = false;
                if (tL_error == null) {
                    vu6Var2.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131748825, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ws6Var.c(true);
                            vu6Var2.a2(0, true, null, true);
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, null));
                        } else if (tL_error.code != -1000) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, null) + "\n" + tL_error.text);
                        }
                    }
                }
                vu6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ us6(ws6 ws6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ws6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
