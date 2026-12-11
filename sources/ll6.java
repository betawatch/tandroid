// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ol6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ ll6(ol6 ol6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ol6Var;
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
        ol6 ol6Var = this.b;
        switch (b) {
            case 0:
                nn6 nn6Var = ol6Var.b0;
                ol6Var.N = false;
                ol6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, null));
                                        break;
                                    }
                                } else {
                                    ol6Var.c(true);
                                    nn6Var.L1(0, true, null, true);
                                    nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                                    break;
                                }
                            } else {
                                nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, null));
                                break;
                            }
                        } else {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, null));
                            break;
                        }
                    }
                } else {
                    ol6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ol6Var.U = tL_auth_sentCode;
                    nn6Var.r1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                nn6 nn6Var2 = ol6Var.b0;
                ol6Var.S = false;
                if (tL_error == null) {
                    nn6Var2.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ol6Var.c(true);
                            nn6Var2.L1(0, true, null, true);
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, null));
                        } else if (tL_error.code != -1000) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751064, null) + "\n" + tL_error.text);
                        }
                    }
                }
                nn6Var2.z1(false, true);
                break;
        }
    }

    public /* synthetic */ ll6(ol6 ol6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ol6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
