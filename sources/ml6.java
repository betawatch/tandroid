// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pl6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ ml6(pl6 pl6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = pl6Var;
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
        pl6 pl6Var = this.b;
        switch (b) {
            case 0:
                nn6 nn6Var = pl6Var.b0;
                pl6Var.N = false;
                pl6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, null));
                                        break;
                                    }
                                } else {
                                    pl6Var.c(true);
                                    nn6Var.K1(0, true, null, true);
                                    nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                                    break;
                                }
                            } else {
                                nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, null));
                                break;
                            }
                        } else {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, null));
                            break;
                        }
                    }
                } else {
                    pl6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    pl6Var.U = tL_auth_sentCode;
                    nn6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                nn6 nn6Var2 = pl6Var.b0;
                pl6Var.S = false;
                if (tL_error == null) {
                    nn6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            pl6Var.c(true);
                            nn6Var2.K1(0, true, null, true);
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, null));
                        } else if (tL_error.code != -1000) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751063, null) + "\n" + tL_error.text);
                        }
                    }
                }
                nn6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ ml6(pl6 pl6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = pl6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
