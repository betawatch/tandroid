// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gcc implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncc b;

    public /* synthetic */ gcc(ncc nccVar, byte b) {
        this.a = b;
        this.b = nccVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ncc nccVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                String[] strArr = nccVar.Z1;
                arrayList.add(sgc.D(null));
                bicVar.G = true;
                bicVar.V();
                String str = nccVar.V1;
                arrayList.add(hcc.i(3, "", str != null ? dcc.A0(dcc.F0(str, null, null, false)) : kh6.M0(2131754983, null), null, null));
                arrayList.add(lcc.i(4, nccVar.R1, nccVar.b2, new ahb(nccVar, bicVar, (byte) 8), new ft8(nccVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(dcc.F0(nccVar.W1, null, null, false));
                sb.append((nccVar.X1 == 1 || strArr == null) ? "" : k10.k(new StringBuilder(" ("), strArr[nccVar.X1], ")"));
                arrayList.add(hcc.i(5, "", dcc.A0(sb.toString()), null, new fcc(nccVar, (byte) 4)));
                arrayList.add(lcc.i(6, nccVar.T1, false, null, new ft8(nccVar, b2), null));
                bicVar.U();
                arrayList.add(sgc.D(null));
                bicVar.V();
                arrayList.add(sgc.c(1, R.drawable.msg_copy, kh6.M0(2131743546, null)));
                bicVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                nccVar.c2 = -1;
                l61 l61Var = nccVar.Q1;
                l61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        nccVar.T1 = pa7.h0(tL_messages_translateResult.result.get(0), false);
                        nccVar.S1 = false;
                        nccVar.a2.O(true);
                        break;
                    } else {
                        l61Var.setText(kh6.M0(2131747497, null));
                        l61Var.setOnClickListener(new fcc(nccVar, (byte) 1));
                        break;
                    }
                } else {
                    js8.u(nccVar.E, nccVar.H0, tL_error, false);
                    l61Var.setText(kh6.M0(2131747497, null));
                    l61Var.setOnClickListener(new fcc(nccVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
