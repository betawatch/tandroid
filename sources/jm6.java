// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ mm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ jm6(mm6 mm6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = mm6Var;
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
        mm6 mm6Var = this.b;
        switch (b) {
            case 0:
                ko6 ko6Var = mm6Var.b0;
                mm6Var.N = false;
                mm6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751064, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, null));
                                        break;
                                    }
                                } else {
                                    mm6Var.c(true);
                                    ko6Var.L1(0, true, null, true);
                                    ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                                    break;
                                }
                            } else {
                                ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131748904, null));
                                break;
                            }
                        } else {
                            ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131748900, null));
                            break;
                        }
                    }
                } else {
                    mm6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    mm6Var.U = tL_auth_sentCode;
                    ko6Var.r1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                ko6 ko6Var2 = mm6Var.b0;
                mm6Var.S = false;
                if (tL_error == null) {
                    ko6Var2.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131748900, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131748904, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            mm6Var.c(true);
                            ko6Var2.L1(0, true, null, true);
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131750641, null));
                        } else if (tL_error.code != -1000) {
                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751064, null) + "\n" + tL_error.text);
                        }
                    }
                }
                ko6Var2.z1(false, true);
                break;
        }
    }

    public /* synthetic */ jm6(mm6 mm6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = mm6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
