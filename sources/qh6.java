// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ th6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ qh6(th6 th6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = th6Var;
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
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                rj6 rj6Var = th6Var.b0;
                th6Var.N = false;
                th6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, null));
                                        break;
                                    }
                                } else {
                                    th6Var.c(true);
                                    rj6Var.J1(0, true, null, true);
                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                                    break;
                                }
                            } else {
                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, null));
                                break;
                            }
                        } else {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, null));
                            break;
                        }
                    }
                } else {
                    th6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    th6Var.U = tL_auth_sentCode;
                    rj6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                rj6 rj6Var2 = th6Var.b0;
                th6Var.S = false;
                if (tL_error == null) {
                    rj6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            th6Var.c(true);
                            rj6Var2.J1(0, true, null, true);
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, null));
                        } else if (tL_error.code != -1000) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, null) + "\n" + tL_error.text);
                        }
                    }
                }
                rj6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ qh6(th6 th6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = th6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
