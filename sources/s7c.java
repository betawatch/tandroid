// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7c implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ s7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        z7c z7cVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                String[] strArr = z7cVar.d2;
                arrayList.add(acc.C(null));
                jdcVar.G = true;
                jdcVar.V();
                String str = z7cVar.Z1;
                arrayList.add(t7c.i(3, "", str != null ? p7c.F0(p7c.K0(str, null, null)) : xd6.M0(2131754983, null), null, null));
                arrayList.add(x7c.i(4, z7cVar.V1, z7cVar.f2, new anb(z7cVar, jdcVar, (byte) 4), new qo8(z7cVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(p7c.K0(z7cVar.a2, null, null));
                sb.append((z7cVar.b2 == 1 || strArr == null) ? "" : b00.k(new StringBuilder(" ("), strArr[z7cVar.b2], ")"));
                arrayList.add(t7c.i(5, "", p7c.F0(sb.toString()), null, new r7c(z7cVar, (byte) 4)));
                arrayList.add(x7c.i(6, z7cVar.X1, false, null, new qo8(z7cVar, b2), null));
                jdcVar.U();
                arrayList.add(acc.C(null));
                jdcVar.V();
                arrayList.add(acc.c(1, R.drawable.msg_copy, xd6.M0(2131743605, null)));
                jdcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z7cVar.g2 = -1;
                d51 d51Var = z7cVar.U1;
                d51Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        z7cVar.X1 = a77.h0(tL_messages_translateResult.result.get(0), false);
                        z7cVar.W1 = false;
                        z7cVar.e2.O(true);
                        break;
                    } else {
                        d51Var.setText(xd6.M0(2131747550, null));
                        d51Var.setOnClickListener(new r7c(z7cVar, (byte) 1));
                        break;
                    }
                } else {
                    tn8.u(z7cVar.F, z7cVar.J0, tL_error, false);
                    d51Var.setText(xd6.M0(2131747550, null));
                    d51Var.setOnClickListener(new r7c(z7cVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
