// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fk6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ ck6(fk6 fk6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = fk6Var;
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
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                dm6 dm6Var = fk6Var.b0;
                fk6Var.N = false;
                fk6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, null));
                                        break;
                                    }
                                } else {
                                    fk6Var.c(true);
                                    dm6Var.J1(0, true, null, true);
                                    dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                                    break;
                                }
                            } else {
                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, null));
                                break;
                            }
                        } else {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, null));
                            break;
                        }
                    }
                } else {
                    fk6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    fk6Var.U = tL_auth_sentCode;
                    dm6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                dm6 dm6Var2 = fk6Var.b0;
                fk6Var.S = false;
                if (tL_error == null) {
                    dm6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            fk6Var.c(true);
                            dm6Var2.J1(0, true, null, true);
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, null));
                        } else if (tL_error.code != -1000) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, null) + "\n" + tL_error.text);
                        }
                    }
                }
                dm6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ ck6(fk6 fk6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = fk6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
