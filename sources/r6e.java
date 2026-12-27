// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6e implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6e b;

    public /* synthetic */ r6e(z6e z6eVar, byte b) {
        this.a = b;
        this.b = z6eVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        z6e z6eVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kce kceVar = (kce) obj2;
                String[] strArr = z6eVar.c2;
                arrayList.add(zae.E(null));
                kceVar.J = true;
                kceVar.V();
                String str = z6eVar.Y1;
                arrayList.add(s6e.i(3, "", str != null ? o6e.B0(o6e.G0(str, null, null)) : oo6.M0(2131754983, null), null, null));
                byte b2 = 2;
                arrayList.add(x6e.i(4, z6eVar.U1, z6eVar.e2, new kkd(z6eVar, kceVar, (byte) 6), new d19(z6eVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(o6e.G0(z6eVar.Z1, null, null));
                sb.append((z6eVar.a2 == 1 || strArr == null) ? "" : w50.k(new StringBuilder(" ("), strArr[z6eVar.a2], ")"));
                arrayList.add(s6e.i(5, "", o6e.B0(sb.toString()), null, new q6e(z6eVar, (byte) 4)));
                arrayList.add(x6e.i(6, z6eVar.W1, false, null, new d19(z6eVar, b2), null));
                kceVar.U();
                arrayList.add(zae.E(null));
                kceVar.V();
                arrayList.add(zae.c(1, R.drawable.msg_copy, oo6.M0(2131743407, null)));
                kceVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z6eVar.f2 = -1;
                y71 y71Var = z6eVar.T1;
                y71Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        z6eVar.W1 = hh7.i0(tL_messages_translateResult.result.get(0), false);
                        z6eVar.V1 = false;
                        z6eVar.d2.O(true);
                        break;
                    } else {
                        y71Var.setText(oo6.M0(2131747396, null));
                        y71Var.setOnClickListener(new q6e(z6eVar, (byte) 1));
                        break;
                    }
                } else {
                    g09.v(z6eVar.H, z6eVar.K0, tL_error, false);
                    y71Var.setText(oo6.M0(2131747396, null));
                    y71Var.setOnClickListener(new q6e(z6eVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
