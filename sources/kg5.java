// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kg5 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kg5(ug5 ug5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = ug5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                bg5 bg5Var = (bg5) obj3;
                spc spcVar = (spc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ug5 ug5Var = this.b;
                c cVar = ug5Var.b;
                if (tL_error == null && spcVar != null) {
                    ArrayList<TL_wallet.tonConnectRequest> arrayList = spcVar.requests;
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
                    if (tonconnectrequest != null && (tonconnectsession = spcVar.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > ug5Var.f.getCurrentTime()) {
                        cVar.H(true, false, false, new lg5(ug5Var, bg5Var, spcVar, tonconnectrequest, cVar.A(), cVar.G() != null ? (byte[]) cVar.G().clone() : null, j, i));
                        break;
                    } else {
                        ug5Var.h = false;
                        bg5Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    ug5Var.h = false;
                    bg5Var.a(null, ug5.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                ege egeVar = (ege) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    egeVar.a(ug5.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, egeVar);
                    break;
                }
                break;
        }
    }
}
