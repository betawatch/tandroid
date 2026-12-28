// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ om6(qm6 qm6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = qm6Var;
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
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                po6 po6Var = qm6Var.e0;
                qm6Var.Q = false;
                qm6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    qm6Var.c(true);
                                    po6Var.a2(0, true, null, true);
                                    po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    qm6Var.W = bundle;
                    e6d e6dVar = (e6d) tLObject;
                    qm6Var.a0 = e6dVar;
                    po6Var.F1(bundle, e6dVar, true);
                    break;
                }
                break;
            default:
                po6 po6Var2 = qm6Var.e0;
                qm6Var.V = false;
                if (tL_error == null) {
                    po6Var2.F1(bundle, (e6d) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            qm6Var.c(true);
                            po6Var2.a2(0, true, null, true);
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, null));
                        } else if (tL_error.code != -1000) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, null) + "\n" + tL_error.text);
                        }
                    }
                }
                po6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ om6(qm6 qm6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = qm6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
