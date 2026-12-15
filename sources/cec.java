// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cec implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jec b;

    public /* synthetic */ cec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar = (tjc) obj2;
                String[] strArr = jecVar.Z1;
                arrayList.add(iic.E(null));
                tjcVar.G = true;
                tjcVar.V();
                String str = jecVar.V1;
                arrayList.add(dec.i(3, "", str != null ? zdc.A0(zdc.F0(str, null, null, false)) : ii6.M0(2131754983, null), null, null));
                arrayList.add(hec.i(4, jecVar.R1, jecVar.b2, new jsb(jecVar, tjcVar, (byte) 6), new zt8(jecVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(zdc.F0(jecVar.W1, null, null, false));
                sb.append((jecVar.X1 == 1 || strArr == null) ? "" : o40.l(new StringBuilder(" ("), strArr[jecVar.X1], ")"));
                arrayList.add(dec.i(5, "", zdc.A0(sb.toString()), null, new bec(jecVar, (byte) 4)));
                arrayList.add(hec.i(6, jecVar.T1, false, null, new zt8(jecVar, b2), null));
                tjcVar.U();
                arrayList.add(iic.E(null));
                tjcVar.V();
                arrayList.add(iic.c(1, R.drawable.msg_copy, ii6.M0(2131743516, null)));
                tjcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                jecVar.c2 = -1;
                o61 o61Var = jecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        jecVar.T1 = bb7.h0(tL_messages_translateResult.result.get(0), false);
                        jecVar.S1 = false;
                        jecVar.a2.O(true);
                        break;
                    } else {
                        o61Var.setText(ii6.M0(2131747473, null));
                        o61Var.setOnClickListener(new bec(jecVar, (byte) 1));
                        break;
                    }
                } else {
                    dt8.v(jecVar.E, jecVar.H0, tL_error, false);
                    o61Var.setText(ii6.M0(2131747473, null));
                    o61Var.setOnClickListener(new bec(jecVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
