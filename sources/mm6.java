// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ mm6(pm6 pm6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = pm6Var;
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
        pm6 pm6Var = this.b;
        switch (b) {
            case 0:
                no6 no6Var = pm6Var.b0;
                pm6Var.N = false;
                pm6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, null));
                                        break;
                                    }
                                } else {
                                    pm6Var.c(true);
                                    no6Var.L1(0, true, null, true);
                                    no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                                    break;
                                }
                            } else {
                                no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748904, null));
                                break;
                            }
                        } else {
                            no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, null));
                            break;
                        }
                    }
                } else {
                    pm6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    pm6Var.U = tL_auth_sentCode;
                    no6Var.r1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                no6 no6Var2 = pm6Var.b0;
                pm6Var.S = false;
                if (tL_error == null) {
                    no6Var2.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131748900, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131748904, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            pm6Var.c(true);
                            no6Var2.L1(0, true, null, true);
                            no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, null));
                        } else if (tL_error.code != -1000) {
                            no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131751064, null) + "\n" + tL_error.text);
                        }
                    }
                }
                no6Var2.z1(false, true);
                break;
        }
    }

    public /* synthetic */ mm6(pm6 pm6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = pm6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
