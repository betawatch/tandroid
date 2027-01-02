// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class taf implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ abf b;

    public /* synthetic */ taf(abf abfVar, byte b) {
        this.a = b;
        this.b = abfVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        abf abfVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jgf jgfVar = (jgf) obj2;
                String[] strArr = abfVar.c2;
                arrayList.add(zef.E(null));
                jgfVar.J = true;
                jgfVar.V();
                String str = abfVar.Y1;
                arrayList.add(uaf.i(3, "", str != null ? qaf.B0(qaf.H0(str, null, null)) : md6.M0(2131754983, null), null, null));
                arrayList.add(yaf.i(4, abfVar.U1, abfVar.e2, new ppe(abfVar, jgfVar, (byte) 5), new nn8(abfVar, (byte) 3), null));
                StringBuilder sb = new StringBuilder();
                sb.append(qaf.H0(abfVar.Z1, null, null));
                sb.append((abfVar.a2 == 1 || strArr == null) ? "" : b50.k(new StringBuilder(" ("), strArr[abfVar.a2], ")"));
                arrayList.add(uaf.i(5, "", qaf.B0(sb.toString()), null, new saf(abfVar, (byte) 4)));
                arrayList.add(yaf.i(6, abfVar.W1, false, null, new nn8(abfVar, (byte) 3), null));
                jgfVar.U();
                arrayList.add(zef.E(null));
                jgfVar.V();
                arrayList.add(zef.c(1, R.drawable.msg_copy, md6.M0(2131743309, null)));
                jgfVar.U();
                break;
            default:
                vpd vpdVar = (vpd) obj;
                bvb bvbVar = (bvb) obj2;
                abfVar.f2 = -1;
                e61 e61Var = abfVar.T1;
                e61Var.setLoading(false);
                if (bvbVar == null) {
                    if (vpdVar != null && !vpdVar.result.isEmpty()) {
                        abfVar.W1 = n57.i0(vpdVar.result.get(0), false);
                        abfVar.V1 = false;
                        abfVar.d2.O(true);
                        break;
                    } else {
                        e61Var.setText(md6.M0(2131747363, null));
                        e61Var.setOnClickListener(new saf(abfVar, (byte) 1));
                        break;
                    }
                } else {
                    qm8.v(abfVar.H, abfVar.K0, bvbVar, false);
                    e61Var.setText(md6.M0(2131747363, null));
                    e61Var.setOnClickListener(new saf(abfVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
