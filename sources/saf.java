// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class saf implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zaf b;

    public /* synthetic */ saf(zaf zafVar, byte b) {
        this.a = b;
        this.b = zafVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zaf zafVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                String[] strArr = zafVar.c2;
                arrayList.add(aff.E(null));
                kgfVar.J = true;
                kgfVar.V();
                String str = zafVar.Y1;
                arrayList.add(taf.i(3, "", str != null ? paf.A0(paf.H0(str, null, null)) : rf6.M0(2131754983, null), null, null));
                arrayList.add(xaf.i(4, zafVar.U1, zafVar.e2, new kpe(zafVar, kgfVar, (byte) 5), new nq8(zafVar, (byte) 3), null));
                StringBuilder sb = new StringBuilder();
                sb.append(paf.H0(zafVar.Z1, null, null));
                sb.append((zafVar.a2 == 1 || strArr == null) ? "" : c50.k(new StringBuilder(" ("), strArr[zafVar.a2], ")"));
                arrayList.add(taf.i(5, "", paf.A0(sb.toString()), null, new raf(zafVar, (byte) 4)));
                arrayList.add(xaf.i(6, zafVar.W1, false, null, new nq8(zafVar, (byte) 3), null));
                kgfVar.U();
                arrayList.add(aff.E(null));
                kgfVar.V();
                arrayList.add(aff.c(1, R.drawable.msg_copy, rf6.M0(2131743371, null)));
                kgfVar.U();
                break;
            default:
                qpd qpdVar = (qpd) obj;
                jxb jxbVar = (jxb) obj2;
                zafVar.f2 = -1;
                k61 k61Var = zafVar.T1;
                k61Var.setLoading(false);
                if (jxbVar == null) {
                    if (qpdVar != null && !qpdVar.result.isEmpty()) {
                        zafVar.W1 = z77.i0(qpdVar.result.get(0), false);
                        zafVar.V1 = false;
                        zafVar.d2.O(true);
                        break;
                    } else {
                        k61Var.setText(rf6.M0(2131747363, null));
                        k61Var.setOnClickListener(new raf(zafVar, (byte) 1));
                        break;
                    }
                } else {
                    qp8.v(zafVar.H, zafVar.K0, jxbVar, false);
                    k61Var.setText(rf6.M0(2131747363, null));
                    k61Var.setOnClickListener(new raf(zafVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
