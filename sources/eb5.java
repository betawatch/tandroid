// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eb5 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eb5(pb5 pb5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = pb5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ua5 ua5Var = (ua5) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                pb5 pb5Var = this.b;
                c cVar = pb5Var.b;
                if (tL_error == null && tonconnectpending != null) {
                    ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            TL_wallet.tonConnectRequest tonconnectrequest2 = arrayList.get(i2);
                            i2++;
                            TL_wallet.tonConnectRequest tonconnectrequest3 = tonconnectrequest2;
                            if (tonconnectrequest3.session_id == j && tonconnectrequest3.msg_id == i) {
                                tonconnectrequest = tonconnectrequest3;
                            }
                        } else {
                            tonconnectrequest = null;
                        }
                    }
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > pb5Var.f.getCurrentTime()) {
                        cVar.H(true, false, false, new fb5(pb5Var, ua5Var, tonconnectpending, tonconnectrequest, cVar.A(), cVar.G() != null ? (byte[]) cVar.G().clone() : null, j, i));
                        break;
                    } else {
                        pb5Var.h = false;
                        ua5Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    pb5Var.h = false;
                    ua5Var.a(null, pb5.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                cqc cqcVar = (cqc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    cqcVar.a(pb5.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, cqcVar);
                    break;
                }
                break;
        }
    }
}
