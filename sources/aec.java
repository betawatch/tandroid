// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aec implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hec b;

    public /* synthetic */ aec(hec hecVar, byte b) {
        this.a = b;
        this.b = hecVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        hec hecVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rjc rjcVar = (rjc) obj2;
                String[] strArr = hecVar.Z1;
                arrayList.add(gic.E(null));
                rjcVar.G = true;
                rjcVar.V();
                String str = hecVar.V1;
                arrayList.add(bec.i(3, "", str != null ? xdc.A0(xdc.F0(str, null, null, false)) : hi6.M0(2131754983, null), null, null));
                arrayList.add(fec.i(4, hecVar.R1, hecVar.b2, new fsb(hecVar, rjcVar, (byte) 6), new yt8(hecVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(xdc.F0(hecVar.W1, null, null, false));
                sb.append((hecVar.X1 == 1 || strArr == null) ? "" : o40.l(new StringBuilder(" ("), strArr[hecVar.X1], ")"));
                arrayList.add(bec.i(5, "", xdc.A0(sb.toString()), null, new zdc(hecVar, (byte) 4)));
                arrayList.add(fec.i(6, hecVar.T1, false, null, new yt8(hecVar, b2), null));
                rjcVar.U();
                arrayList.add(gic.E(null));
                rjcVar.V();
                arrayList.add(gic.c(1, R.drawable.msg_copy, hi6.M0(2131743516, null)));
                rjcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                hecVar.c2 = -1;
                o61 o61Var = hecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        hecVar.T1 = ab7.h0(tL_messages_translateResult.result.get(0), false);
                        hecVar.S1 = false;
                        hecVar.a2.O(true);
                        break;
                    } else {
                        o61Var.setText(hi6.M0(2131747473, null));
                        o61Var.setOnClickListener(new zdc(hecVar, (byte) 1));
                        break;
                    }
                } else {
                    ct8.v(hecVar.E, hecVar.H0, tL_error, false);
                    o61Var.setText(hi6.M0(2131747473, null));
                    o61Var.setOnClickListener(new zdc(hecVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
