// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kk6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ hk6(kk6 kk6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = kk6Var;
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
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                im6 im6Var = kk6Var.b0;
                kk6Var.N = false;
                kk6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, null));
                                        break;
                                    }
                                } else {
                                    kk6Var.c(true);
                                    im6Var.J1(0, true, null, true);
                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, null));
                                    break;
                                }
                            } else {
                                im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748930, null));
                                break;
                            }
                        } else {
                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, null));
                            break;
                        }
                    }
                } else {
                    kk6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    kk6Var.U = tL_auth_sentCode;
                    im6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                im6 im6Var2 = kk6Var.b0;
                kk6Var.S = false;
                if (tL_error == null) {
                    im6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131748926, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131748930, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            kk6Var.c(true);
                            im6Var2.J1(0, true, null, true);
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, null));
                        } else if (tL_error.code != -1000) {
                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751063, null) + "\n" + tL_error.text);
                        }
                    }
                }
                im6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ hk6(kk6 kk6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = kk6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
