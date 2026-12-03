// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s9c implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9c b;

    public /* synthetic */ s9c(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        z9c z9cVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                String[] strArr = z9cVar.Z1;
                arrayList.add(cec.D(null));
                lfcVar.G = true;
                lfcVar.V();
                String str = z9cVar.V1;
                arrayList.add(t9c.i(3, "", str != null ? p9c.z0(p9c.E0(str, null, null)) : qf6.M0(2131754983, null), null, null));
                arrayList.add(x9c.i(4, z9cVar.R1, z9cVar.b2, new aob(z9cVar, lfcVar, (byte) 5), new kq8(z9cVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(p9c.E0(z9cVar.W1, null, null));
                sb.append((z9cVar.X1 == 1 || strArr == null) ? "" : a10.k(new StringBuilder(" ("), strArr[z9cVar.X1], ")"));
                arrayList.add(t9c.i(5, "", p9c.z0(sb.toString()), null, new r9c(z9cVar, (byte) 4)));
                arrayList.add(x9c.i(6, z9cVar.T1, false, null, new kq8(z9cVar, b2), null));
                lfcVar.U();
                arrayList.add(cec.D(null));
                lfcVar.V();
                arrayList.add(cec.c(1, R.drawable.msg_copy, qf6.M0(2131743597, null)));
                lfcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z9cVar.c2 = -1;
                b61 b61Var = z9cVar.Q1;
                b61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        z9cVar.T1 = u87.h0(tL_messages_translateResult.result.get(0), false);
                        z9cVar.S1 = false;
                        z9cVar.a2.O(true);
                        break;
                    } else {
                        b61Var.setText(qf6.M0(2131747545, null));
                        b61Var.setOnClickListener(new r9c(z9cVar, (byte) 1));
                        break;
                    }
                } else {
                    op8.u(z9cVar.E, z9cVar.H0, tL_error, false);
                    b61Var.setText(qf6.M0(2131747545, null));
                    b61Var.setOnClickListener(new r9c(z9cVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
