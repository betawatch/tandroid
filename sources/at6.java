// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class at6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ct6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ at6(ct6 ct6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ct6Var;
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
        ct6 ct6Var = this.b;
        switch (b) {
            case 0:
                bv6 bv6Var = ct6Var.e0;
                ct6Var.Q = false;
                ct6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    ct6Var.c(true);
                                    bv6Var.a2(0, true, null, true);
                                    bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    ct6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ct6Var.a0 = tL_auth_sentCode;
                    bv6Var.F1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                bv6 bv6Var2 = ct6Var.e0;
                ct6Var.V = false;
                if (tL_error == null) {
                    bv6Var2.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131748825, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ct6Var.c(true);
                            bv6Var2.a2(0, true, null, true);
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, null));
                        } else if (tL_error.code != -1000) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, null) + "\n" + tL_error.text);
                        }
                    }
                }
                bv6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ at6(ct6 ct6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ct6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
