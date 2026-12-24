// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tgc implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ahc b;

    public /* synthetic */ tgc(ahc ahcVar, byte b) {
        this.a = b;
        this.b = ahcVar;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ahc ahcVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                String[] strArr = ahcVar.Z1;
                arrayList.add(ykc.E(null));
                jmcVar.G = true;
                jmcVar.V();
                String str = ahcVar.V1;
                arrayList.add(ugc.i(3, "", str != null ? qgc.B0(qgc.G0(str, null, null)) : wi6.M0(2131754983, null), null, null));
                byte b2 = 2;
                arrayList.add(ygc.i(4, ahcVar.R1, ahcVar.b2, new sub(ahcVar, jmcVar, (byte) 6), new sv8(ahcVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(qgc.G0(ahcVar.W1, null, null));
                sb.append((ahcVar.X1 == 1 || strArr == null) ? "" : o40.l(new StringBuilder(" ("), strArr[ahcVar.X1], ")"));
                arrayList.add(ugc.i(5, "", qgc.B0(sb.toString()), null, new sgc(ahcVar, (byte) 4)));
                arrayList.add(ygc.i(6, ahcVar.T1, false, null, new sv8(ahcVar, b2), null));
                jmcVar.U();
                arrayList.add(ykc.E(null));
                jmcVar.V();
                arrayList.add(ykc.c(1, R.drawable.msg_copy, wi6.M0(2131743435, null)));
                jmcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ahcVar.c2 = -1;
                l61 l61Var = ahcVar.Q1;
                l61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        ahcVar.T1 = fc7.i0(tL_messages_translateResult.result.get(0), false);
                        ahcVar.S1 = false;
                        ahcVar.a2.O(true);
                        break;
                    } else {
                        l61Var.setText(wi6.M0(2131747424, null));
                        l61Var.setOnClickListener(new sgc(ahcVar, (byte) 1));
                        break;
                    }
                } else {
                    vu8.v(ahcVar.E, ahcVar.H0, tL_error, false);
                    l61Var.setText(wi6.M0(2131747424, null));
                    l61Var.setOnClickListener(new sgc(ahcVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
