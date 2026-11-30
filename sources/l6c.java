// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6c implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6c b;

    public /* synthetic */ l6c(s6c s6cVar, byte b) {
        this.a = b;
        this.b = s6cVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        s6c s6cVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                String[] strArr = s6cVar.d2;
                arrayList.add(tac.C(null));
                cccVar.G = true;
                cccVar.V();
                String str = s6cVar.Z1;
                arrayList.add(m6c.i(3, "", str != null ? i6c.F0(i6c.K0(str, null, null)) : sc6.M0(2131754983, null), null, null));
                arrayList.add(q6c.i(4, s6cVar.V1, s6cVar.f2, new slb(s6cVar, cccVar, (byte) 4), new in8(s6cVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(i6c.K0(s6cVar.a2, null, null));
                sb.append((s6cVar.b2 == 1 || strArr == null) ? "" : b00.k(new StringBuilder(" ("), strArr[s6cVar.b2], ")"));
                arrayList.add(m6c.i(5, "", i6c.F0(sb.toString()), null, new k6c(s6cVar, (byte) 4)));
                arrayList.add(q6c.i(6, s6cVar.X1, false, null, new in8(s6cVar, b2), null));
                cccVar.U();
                arrayList.add(tac.C(null));
                cccVar.V();
                arrayList.add(tac.c(1, R.drawable.msg_copy, sc6.M0(2131743605, null)));
                cccVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                s6cVar.g2 = -1;
                d51 d51Var = s6cVar.U1;
                d51Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        s6cVar.X1 = y57.h0(tL_messages_translateResult.result.get(0), false);
                        s6cVar.W1 = false;
                        s6cVar.e2.O(true);
                        break;
                    } else {
                        d51Var.setText(sc6.M0(2131747550, null));
                        d51Var.setOnClickListener(new k6c(s6cVar, (byte) 1));
                        break;
                    }
                } else {
                    km8.u(s6cVar.F, s6cVar.J0, tL_error, false);
                    d51Var.setText(sc6.M0(2131747550, null));
                    d51Var.setOnClickListener(new k6c(s6cVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
