// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ qj6(tj6 tj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = tj6Var;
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
        tj6 tj6Var = this.b;
        switch (b) {
            case 0:
                rl6 rl6Var = tj6Var.b0;
                tj6Var.N = false;
                tj6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751062, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, null));
                                        break;
                                    }
                                } else {
                                    tj6Var.c(true);
                                    rl6Var.J1(0, true, null, true);
                                    rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                                    break;
                                }
                            } else {
                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748929, null));
                                break;
                            }
                        } else {
                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, null));
                            break;
                        }
                    }
                } else {
                    tj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    tj6Var.U = tL_auth_sentCode;
                    rl6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                rl6 rl6Var2 = tj6Var.b0;
                tj6Var.S = false;
                if (tL_error == null) {
                    rl6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748925, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748929, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            tj6Var.c(true);
                            rl6Var2.J1(0, true, null, true);
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131750639, null));
                        } else if (tL_error.code != -1000) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751062, null) + "\n" + tL_error.text);
                        }
                    }
                }
                rl6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ qj6(tj6 tj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = tj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
