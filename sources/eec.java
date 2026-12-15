// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eec implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lec b;

    public /* synthetic */ eec(lec lecVar, byte b) {
        this.a = b;
        this.b = lecVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                String[] strArr = lecVar.Z1;
                arrayList.add(kic.E(null));
                vjcVar.G = true;
                vjcVar.V();
                String str = lecVar.V1;
                arrayList.add(fec.i(3, "", str != null ? bec.A0(bec.F0(str, null, null, false)) : ki6.M0(2131754983, null), null, null));
                arrayList.add(jec.i(4, lecVar.R1, lecVar.b2, new msb(lecVar, vjcVar, (byte) 6), new bu8(lecVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(bec.F0(lecVar.W1, null, null, false));
                sb.append((lecVar.X1 == 1 || strArr == null) ? "" : o40.l(new StringBuilder(" ("), strArr[lecVar.X1], ")"));
                arrayList.add(fec.i(5, "", bec.A0(sb.toString()), null, new dec(lecVar, (byte) 4)));
                arrayList.add(jec.i(6, lecVar.T1, false, null, new bu8(lecVar, b2), null));
                vjcVar.U();
                arrayList.add(kic.E(null));
                vjcVar.V();
                arrayList.add(kic.c(1, R.drawable.msg_copy, ki6.M0(2131743516, null)));
                vjcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                lecVar.c2 = -1;
                o61 o61Var = lecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        lecVar.T1 = db7.h0(tL_messages_translateResult.result.get(0), false);
                        lecVar.S1 = false;
                        lecVar.a2.O(true);
                        break;
                    } else {
                        o61Var.setText(ki6.M0(2131747473, null));
                        o61Var.setOnClickListener(new dec(lecVar, (byte) 1));
                        break;
                    }
                } else {
                    ft8.v(lecVar.E, lecVar.H0, tL_error, false);
                    o61Var.setText(ki6.M0(2131747473, null));
                    o61Var.setOnClickListener(new dec(lecVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
