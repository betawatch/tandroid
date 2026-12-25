// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qg5 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bh5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qg5(bh5 bh5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = bh5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                hg5 hg5Var = (hg5) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                bh5 bh5Var = this.b;
                c cVar = bh5Var.b;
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
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > bh5Var.f.getCurrentTime()) {
                        cVar.H(true, false, false, new rg5(bh5Var, hg5Var, tonconnectpending, tonconnectrequest, cVar.A(), cVar.G() != null ? (byte[]) cVar.G().clone() : null, j, i));
                        break;
                    } else {
                        bh5Var.h = false;
                        hg5Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    bh5Var.h = false;
                    hg5Var.a(null, bh5.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                cxc cxcVar = (cxc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    cxcVar.a(bh5.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, cxcVar);
                    break;
                }
                break;
        }
    }
}
