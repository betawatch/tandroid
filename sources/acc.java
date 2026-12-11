// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class acc implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hcc b;

    public /* synthetic */ acc(hcc hccVar, byte b) {
        this.a = b;
        this.b = hccVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        hcc hccVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                String[] strArr = hccVar.Z1;
                arrayList.add(ggc.D(null));
                rhcVar.G = true;
                rhcVar.V();
                String str = hccVar.V1;
                arrayList.add(bcc.i(3, "", str != null ? xbc.A0(xbc.F0(str, null, null, false)) : jh6.M0(2131754983, null), null, null));
                arrayList.add(fcc.i(4, hccVar.R1, hccVar.b2, new tib(hccVar, rhcVar, (byte) 7), new vs8(hccVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(xbc.F0(hccVar.W1, null, null, false));
                sb.append((hccVar.X1 == 1 || strArr == null) ? "" : j10.k(new StringBuilder(" ("), strArr[hccVar.X1], ")"));
                arrayList.add(bcc.i(5, "", xbc.A0(sb.toString()), null, new zbc(hccVar, (byte) 4)));
                arrayList.add(fcc.i(6, hccVar.T1, false, null, new vs8(hccVar, b2), null));
                rhcVar.U();
                arrayList.add(ggc.D(null));
                rhcVar.V();
                arrayList.add(ggc.c(1, R.drawable.msg_copy, jh6.M0(2131743532, null)));
                rhcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                hccVar.c2 = -1;
                l61 l61Var = hccVar.Q1;
                l61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        hccVar.T1 = ca7.h0(tL_messages_translateResult.result.get(0), false);
                        hccVar.S1 = false;
                        hccVar.a2.O(true);
                        break;
                    } else {
                        l61Var.setText(jh6.M0(2131747489, null));
                        l61Var.setOnClickListener(new zbc(hccVar, (byte) 1));
                        break;
                    }
                } else {
                    zr8.u(hccVar.E, hccVar.H0, tL_error, false);
                    l61Var.setText(jh6.M0(2131747489, null));
                    l61Var.setOnClickListener(new zbc(hccVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
