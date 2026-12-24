// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cn6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ an6(cn6 cn6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = cn6Var;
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
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                cp6 cp6Var = cn6Var.b0;
                cn6Var.N = false;
                cn6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, null));
                                        break;
                                    }
                                } else {
                                    cn6Var.c(true);
                                    cp6Var.T1(0, true, null, true);
                                    cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                                    break;
                                }
                            } else {
                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, null));
                                break;
                            }
                        } else {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, null));
                            break;
                        }
                    }
                } else {
                    cn6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    cn6Var.U = tL_auth_sentCode;
                    cp6Var.y1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                cp6 cp6Var2 = cn6Var.b0;
                cn6Var.S = false;
                if (tL_error == null) {
                    cp6Var2.y1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            cn6Var.c(true);
                            cp6Var2.T1(0, true, null, true);
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, null));
                        } else if (tL_error.code != -1000) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751061, null) + "\n" + tL_error.text);
                        }
                    }
                }
                cp6Var2.H1(false, true);
                break;
        }
    }

    public /* synthetic */ an6(cn6 cn6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = cn6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
