// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ mn6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ jn6(mn6 mn6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = mn6Var;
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
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                kp6 kp6Var = mn6Var.e0;
                mn6Var.Q = false;
                mn6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    mn6Var.c(true);
                                    kp6Var.a2(0, true, null, true);
                                    kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    mn6Var.W = bundle;
                    y8d y8dVar = (y8d) tLObject;
                    mn6Var.a0 = y8dVar;
                    kp6Var.F1(bundle, y8dVar, true);
                    break;
                }
                break;
            default:
                kp6 kp6Var2 = mn6Var.e0;
                mn6Var.V = false;
                if (tL_error == null) {
                    kp6Var2.F1(bundle, (y8d) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131748825, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            mn6Var.c(true);
                            kp6Var2.a2(0, true, null, true);
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, null));
                        } else if (tL_error.code != -1000) {
                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, null) + "\n" + tL_error.text);
                        }
                    }
                }
                kp6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ jn6(mn6 mn6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = mn6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
