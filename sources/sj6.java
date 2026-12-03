// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ vj6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ sj6(vj6 vj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = vj6Var;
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
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                tl6 tl6Var = vj6Var.b0;
                vj6Var.N = false;
                vj6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131751062, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131750639, null));
                                        break;
                                    }
                                } else {
                                    vj6Var.c(true);
                                    tl6Var.J1(0, true, null, true);
                                    tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                                    break;
                                }
                            } else {
                                tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131748929, null));
                                break;
                            }
                        } else {
                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131748925, null));
                            break;
                        }
                    }
                } else {
                    vj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    vj6Var.U = tL_auth_sentCode;
                    tl6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                tl6 tl6Var2 = vj6Var.b0;
                vj6Var.S = false;
                if (tL_error == null) {
                    tl6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131748925, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131748929, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            vj6Var.c(true);
                            tl6Var2.J1(0, true, null, true);
                            tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131750639, null));
                        } else if (tL_error.code != -1000) {
                            tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751062, null) + "\n" + tL_error.text);
                        }
                    }
                }
                tl6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ sj6(vj6 vj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = vj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
