// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rnc implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ync b;

    public /* synthetic */ rnc(ync yncVar, byte b) {
        this.a = b;
        this.b = yncVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ync yncVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                String[] strArr = yncVar.c2;
                arrayList.add(yrc.E(null));
                jtcVar.J = true;
                jtcVar.V();
                String str = yncVar.Y1;
                arrayList.add(snc.i(3, "", str != null ? onc.B0(onc.G0(str, null, null)) : uo6.M0(2131754983, null), null, null));
                byte b2 = 2;
                arrayList.add(wnc.i(4, yncVar.U1, yncVar.e2, new i1c(yncVar, jtcVar, (byte) 6), new h19(yncVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(onc.G0(yncVar.Z1, null, null));
                sb.append((yncVar.a2 == 1 || strArr == null) ? "" : y50.k(new StringBuilder(" ("), strArr[yncVar.a2], ")"));
                arrayList.add(snc.i(5, "", onc.B0(sb.toString()), null, new qnc(yncVar, (byte) 4)));
                arrayList.add(wnc.i(6, yncVar.W1, false, null, new h19(yncVar, b2), null));
                jtcVar.U();
                arrayList.add(yrc.E(null));
                jtcVar.V();
                arrayList.add(yrc.c(1, R.drawable.msg_copy, uo6.M0(2131743407, null)));
                jtcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yncVar.f2 = -1;
                d81 d81Var = yncVar.T1;
                d81Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        yncVar.W1 = qh7.i0(tL_messages_translateResult.result.get(0), false);
                        yncVar.V1 = false;
                        yncVar.d2.O(true);
                        break;
                    } else {
                        d81Var.setText(uo6.M0(2131747396, null));
                        d81Var.setOnClickListener(new qnc(yncVar, (byte) 1));
                        break;
                    }
                } else {
                    k09.v(yncVar.H, yncVar.K0, tL_error, false);
                    d81Var.setText(uo6.M0(2131747396, null));
                    d81Var.setOnClickListener(new qnc(yncVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
