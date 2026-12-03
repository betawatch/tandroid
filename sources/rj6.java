// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ rj6(uj6 uj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = uj6Var;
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
        uj6 uj6Var = this.b;
        switch (b) {
            case 0:
                sl6 sl6Var = uj6Var.b0;
                uj6Var.N = false;
                uj6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, null));
                                        break;
                                    }
                                } else {
                                    uj6Var.c(true);
                                    sl6Var.J1(0, true, null, true);
                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                                    break;
                                }
                            } else {
                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748929, null));
                                break;
                            }
                        } else {
                            sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, null));
                            break;
                        }
                    }
                } else {
                    uj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    uj6Var.U = tL_auth_sentCode;
                    sl6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                sl6 sl6Var2 = uj6Var.b0;
                uj6Var.S = false;
                if (tL_error == null) {
                    sl6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131748929, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            uj6Var.c(true);
                            sl6Var2.J1(0, true, null, true);
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, null));
                        } else if (tL_error.code != -1000) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, null) + "\n" + tL_error.text);
                        }
                    }
                }
                sl6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ rj6(uj6 uj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = uj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
