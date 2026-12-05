// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gbc implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;

    public /* synthetic */ gbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nbc nbcVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ahc ahcVar = (ahc) obj2;
                String[] strArr = nbcVar.Z1;
                arrayList.add(rfc.D(null));
                ahcVar.G = true;
                ahcVar.V();
                String str = nbcVar.V1;
                arrayList.add(hbc.i(3, "", str != null ? dbc.A0(dbc.F0(str, null, null)) : ag6.M0(2131754983, null), null, null));
                arrayList.add(lbc.i(4, nbcVar.R1, nbcVar.b2, new npb(nbcVar, ahcVar, (byte) 6), new tr8(nbcVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(dbc.F0(nbcVar.W1, null, null));
                sb.append((nbcVar.X1 == 1 || strArr == null) ? "" : a10.k(new StringBuilder(" ("), strArr[nbcVar.X1], ")"));
                arrayList.add(hbc.i(5, "", dbc.A0(sb.toString()), null, new fbc(nbcVar, (byte) 4)));
                arrayList.add(lbc.i(6, nbcVar.T1, false, null, new tr8(nbcVar, b2), null));
                ahcVar.U();
                arrayList.add(rfc.D(null));
                ahcVar.V();
                arrayList.add(rfc.c(1, R.drawable.msg_copy, ag6.M0(2131743554, null)));
                ahcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                nbcVar.c2 = -1;
                b61 b61Var = nbcVar.Q1;
                b61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        nbcVar.T1 = e97.h0(tL_messages_translateResult.result.get(0), false);
                        nbcVar.S1 = false;
                        nbcVar.a2.O(true);
                        break;
                    } else {
                        b61Var.setText(ag6.M0(2131747505, null));
                        b61Var.setOnClickListener(new fbc(nbcVar, (byte) 1));
                        break;
                    }
                } else {
                    xq8.u(nbcVar.E, nbcVar.H0, tL_error, false);
                    b61Var.setText(ag6.M0(2131747505, null));
                    b61Var.setOnClickListener(new fbc(nbcVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
