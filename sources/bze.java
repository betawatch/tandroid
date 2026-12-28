// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bze implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ize b;

    public /* synthetic */ bze(ize izeVar, byte b) {
        this.a = b;
        this.b = izeVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ize izeVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                String[] strArr = izeVar.c2;
                arrayList.add(d3f.E(null));
                o4fVar.J = true;
                o4fVar.V();
                String str = izeVar.Y1;
                arrayList.add(cze.i(3, "", str != null ? yye.B0(yye.G0(str, null, null)) : ki6.M0(2131754983, null), null, null));
                byte b2 = 2;
                arrayList.add(gze.i(4, izeVar.U1, izeVar.e2, new lde(izeVar, o4fVar, (byte) 6), new tt8(izeVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(yye.G0(izeVar.Z1, null, null));
                sb.append((izeVar.a2 == 1 || strArr == null) ? "" : h50.k(new StringBuilder(" ("), strArr[izeVar.a2], ")"));
                arrayList.add(cze.i(5, "", yye.B0(sb.toString()), null, new aze(izeVar, (byte) 4)));
                arrayList.add(gze.i(6, izeVar.W1, false, null, new tt8(izeVar, b2), null));
                o4fVar.U();
                arrayList.add(d3f.E(null));
                o4fVar.V();
                arrayList.add(d3f.c(1, R.drawable.msg_copy, ki6.M0(2131743407, null)));
                o4fVar.U();
                break;
            default:
                ied iedVar = (ied) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                izeVar.f2 = -1;
                v61 v61Var = izeVar.T1;
                v61Var.setLoading(false);
                if (tL_error == null) {
                    if (iedVar != null && !iedVar.result.isEmpty()) {
                        izeVar.W1 = xa7.i0(iedVar.result.get(0), false);
                        izeVar.V1 = false;
                        izeVar.d2.O(true);
                        break;
                    } else {
                        v61Var.setText(ki6.M0(2131747396, null));
                        v61Var.setOnClickListener(new aze(izeVar, (byte) 1));
                        break;
                    }
                } else {
                    vs8.v(izeVar.H, izeVar.K0, tL_error, false);
                    v61Var.setText(ki6.M0(2131747396, null));
                    v61Var.setOnClickListener(new aze(izeVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
