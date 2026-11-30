// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xg6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ ug6(xg6 xg6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = xg6Var;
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
        xg6 xg6Var = this.b;
        switch (b) {
            case 0:
                vi6 vi6Var = xg6Var.b0;
                xg6Var.N = false;
                xg6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, null));
                                        break;
                                    }
                                } else {
                                    xg6Var.c(true);
                                    vi6Var.I1(0, true, null, true);
                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                                    break;
                                }
                            } else {
                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, null));
                                break;
                            }
                        } else {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, null));
                            break;
                        }
                    }
                } else {
                    xg6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    xg6Var.U = tL_auth_sentCode;
                    vi6Var.p1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                vi6 vi6Var2 = xg6Var.b0;
                xg6Var.S = false;
                if (tL_error == null) {
                    vi6Var2.p1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            xg6Var.c(true);
                            vi6Var2.I1(0, true, null, true);
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, null));
                        } else if (tL_error.code != -1000) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, null) + "\n" + tL_error.text);
                        }
                    }
                }
                vi6Var2.x1(false, true);
                break;
        }
    }

    public /* synthetic */ ug6(xg6 xg6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = xg6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
