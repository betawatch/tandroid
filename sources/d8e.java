// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8e implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l8e b;

    public /* synthetic */ d8e(l8e l8eVar, byte b) {
        this.a = b;
        this.b = l8eVar;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        l8e l8eVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                String[] strArr = l8eVar.c2;
                arrayList.add(lce.E(null));
                wdeVar.J = true;
                wdeVar.V();
                String str = l8eVar.Y1;
                arrayList.add(e8e.i(3, "", str != null ? a8e.B0(a8e.G0(str, null, null)) : qo6.M0(2131754983, null), null, null));
                byte b2 = 2;
                arrayList.add(j8e.i(4, l8eVar.U1, l8eVar.e2, new tld(l8eVar, wdeVar, (byte) 6), new d29(l8eVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(a8e.G0(l8eVar.Z1, null, null));
                sb.append((l8eVar.a2 == 1 || strArr == null) ? "" : w50.k(new StringBuilder(" ("), strArr[l8eVar.a2], ")"));
                arrayList.add(e8e.i(5, "", a8e.B0(sb.toString()), null, new c8e(l8eVar, (byte) 4)));
                arrayList.add(j8e.i(6, l8eVar.W1, false, null, new d29(l8eVar, b2), null));
                wdeVar.U();
                arrayList.add(lce.E(null));
                wdeVar.V();
                arrayList.add(lce.c(1, R.drawable.msg_copy, qo6.M0(2131743407, null)));
                wdeVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                l8eVar.f2 = -1;
                z71 z71Var = l8eVar.T1;
                z71Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        l8eVar.W1 = vh7.i0(tL_messages_translateResult.result.get(0), false);
                        l8eVar.V1 = false;
                        l8eVar.d2.O(true);
                        break;
                    } else {
                        z71Var.setText(qo6.M0(2131747396, null));
                        z71Var.setOnClickListener(new c8e(l8eVar, (byte) 1));
                        break;
                    }
                } else {
                    g19.v(l8eVar.H, l8eVar.K0, tL_error, false);
                    z71Var.setText(qo6.M0(2131747396, null));
                    z71Var.setOnClickListener(new c8e(l8eVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
