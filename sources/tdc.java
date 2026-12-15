// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tdc implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aec b;

    public /* synthetic */ tdc(aec aecVar, byte b) {
        this.a = b;
        this.b = aecVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        aec aecVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kjc kjcVar = (kjc) obj2;
                String[] strArr = aecVar.Z1;
                arrayList.add(zhc.E(null));
                kjcVar.G = true;
                kjcVar.V();
                String str = aecVar.V1;
                arrayList.add(udc.i(3, "", str != null ? qdc.A0(qdc.F0(str, null, null, false)) : fi6.M0(2131754983, null), null, null));
                arrayList.add(ydc.i(4, aecVar.R1, aecVar.b2, new yrb(aecVar, kjcVar, (byte) 6), new vt8(aecVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(qdc.F0(aecVar.W1, null, null, false));
                sb.append((aecVar.X1 == 1 || strArr == null) ? "" : o40.l(new StringBuilder(" ("), strArr[aecVar.X1], ")"));
                arrayList.add(udc.i(5, "", qdc.A0(sb.toString()), null, new sdc(aecVar, (byte) 4)));
                arrayList.add(ydc.i(6, aecVar.T1, false, null, new vt8(aecVar, b2), null));
                kjcVar.U();
                arrayList.add(zhc.E(null));
                kjcVar.V();
                arrayList.add(zhc.c(1, R.drawable.msg_copy, fi6.M0(2131743516, null)));
                kjcVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                aecVar.c2 = -1;
                o61 o61Var = aecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        aecVar.T1 = xa7.h0(tL_messages_translateResult.result.get(0), false);
                        aecVar.S1 = false;
                        aecVar.a2.O(true);
                        break;
                    } else {
                        o61Var.setText(fi6.M0(2131747473, null));
                        o61Var.setOnClickListener(new sdc(aecVar, (byte) 1));
                        break;
                    }
                } else {
                    zs8.v(aecVar.E, aecVar.H0, tL_error, false);
                    o61Var.setText(fi6.M0(2131747473, null));
                    o61Var.setOnClickListener(new sdc(aecVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
