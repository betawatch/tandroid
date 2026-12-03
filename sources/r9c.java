// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r9c implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9c b;

    public /* synthetic */ r9c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        y9c y9cVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                String[] strArr = y9cVar.Z1;
                arrayList.add(bec.D(null));
                kfcVar.G = true;
                kfcVar.V();
                String str = y9cVar.V1;
                arrayList.add(s9c.i(3, "", str != null ? o9c.z0(o9c.E0(str, null, null)) : of6.M0(2131754983, null), null, null));
                arrayList.add(w9c.i(4, y9cVar.R1, y9cVar.b2, new znb(y9cVar, kfcVar, (byte) 5), new jq8(y9cVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(o9c.E0(y9cVar.W1, null, null));
                sb.append((y9cVar.X1 == 1 || strArr == null) ? "" : z00.k(new StringBuilder(" ("), strArr[y9cVar.X1], ")"));
                arrayList.add(s9c.i(5, "", o9c.z0(sb.toString()), null, new q9c(y9cVar, (byte) 4)));
                arrayList.add(w9c.i(6, y9cVar.T1, false, null, new jq8(y9cVar, b2), null));
                kfcVar.U();
                arrayList.add(bec.D(null));
                kfcVar.V();
                arrayList.add(bec.c(1, R.drawable.msg_copy, of6.M0(2131743599, null)));
                kfcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                y9cVar.c2 = -1;
                a61 a61Var = y9cVar.Q1;
                a61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        y9cVar.T1 = s87.h0(tL_messages_translateResult.result.get(0), false);
                        y9cVar.S1 = false;
                        y9cVar.a2.O(true);
                        break;
                    } else {
                        a61Var.setText(of6.M0(2131747545, null));
                        a61Var.setOnClickListener(new q9c(y9cVar, (byte) 1));
                        break;
                    }
                } else {
                    np8.u(y9cVar.E, y9cVar.H0, tL_error, false);
                    a61Var.setText(of6.M0(2131747545, null));
                    a61Var.setOnClickListener(new q9c(y9cVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
