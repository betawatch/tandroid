// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mbc implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tbc b;

    public /* synthetic */ mbc(tbc tbcVar, byte b) {
        this.a = b;
        this.b = tbcVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tbc tbcVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                String[] strArr = tbcVar.Z1;
                arrayList.add(yfc.D(null));
                hhcVar.G = true;
                hhcVar.V();
                String str = tbcVar.V1;
                arrayList.add(nbc.i(3, "", str != null ? jbc.A0(jbc.F0(str, null, null, false)) : fg6.M0(2131754983, null), null, null));
                arrayList.add(rbc.i(4, tbcVar.R1, tbcVar.b2, new vpb(tbcVar, hhcVar, (byte) 6), new as8(tbcVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(jbc.F0(tbcVar.W1, null, null, false));
                sb.append((tbcVar.X1 == 1 || strArr == null) ? "" : f10.k(new StringBuilder(" ("), strArr[tbcVar.X1], ")"));
                arrayList.add(nbc.i(5, "", jbc.A0(sb.toString()), null, new lbc(tbcVar, (byte) 4)));
                arrayList.add(rbc.i(6, tbcVar.T1, false, null, new as8(tbcVar, b2), null));
                hhcVar.U();
                arrayList.add(yfc.D(null));
                hhcVar.V();
                arrayList.add(yfc.c(1, R.drawable.msg_copy, fg6.M0(2131743555, null)));
                hhcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                tbcVar.c2 = -1;
                g61 g61Var = tbcVar.Q1;
                g61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        tbcVar.T1 = k97.h0(tL_messages_translateResult.result.get(0), false);
                        tbcVar.S1 = false;
                        tbcVar.a2.O(true);
                        break;
                    } else {
                        g61Var.setText(fg6.M0(2131747506, null));
                        g61Var.setOnClickListener(new lbc(tbcVar, (byte) 1));
                        break;
                    }
                } else {
                    er8.u(tbcVar.E, tbcVar.H0, tL_error, false);
                    g61Var.setText(fg6.M0(2131747506, null));
                    g61Var.setOnClickListener(new lbc(tbcVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
