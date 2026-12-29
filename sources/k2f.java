// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2f implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2f b;

    public /* synthetic */ k2f(r2f r2fVar, byte b) {
        this.a = b;
        this.b = r2fVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        r2f r2fVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                String[] strArr = r2fVar.c2;
                arrayList.add(v6f.E(null));
                f8fVar.J = true;
                f8fVar.V();
                String str = r2fVar.Y1;
                byte b2 = 3;
                arrayList.add(l2f.i(3, "", str != null ? h2f.B0(h2f.H0(str, null, null)) : fj6.M0(2131754983, null), null, null));
                arrayList.add(p2f.i(4, r2fVar.U1, r2fVar.e2, new hge(r2fVar, f8fVar, (byte) 6), new lv8(r2fVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(h2f.H0(r2fVar.Z1, null, null));
                sb.append((r2fVar.a2 == 1 || strArr == null) ? "" : h50.k(new StringBuilder(" ("), strArr[r2fVar.a2], ")"));
                arrayList.add(l2f.i(5, "", h2f.B0(sb.toString()), null, new j2f(r2fVar, (byte) 4)));
                arrayList.add(p2f.i(6, r2fVar.W1, false, null, new lv8(r2fVar, b2), null));
                f8fVar.U();
                arrayList.add(v6f.E(null));
                f8fVar.V();
                arrayList.add(v6f.c(1, R.drawable.msg_copy, fj6.M0(2131743373, null)));
                f8fVar.U();
                break;
            default:
                chd chdVar = (chd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                r2fVar.f2 = -1;
                w61 w61Var = r2fVar.T1;
                w61Var.setLoading(false);
                if (tL_error == null) {
                    if (chdVar != null && !chdVar.result.isEmpty()) {
                        r2fVar.W1 = dc7.i0(chdVar.result.get(0), false);
                        r2fVar.V1 = false;
                        r2fVar.d2.O(true);
                        break;
                    } else {
                        w61Var.setText(fj6.M0(2131747363, null));
                        w61Var.setOnClickListener(new j2f(r2fVar, (byte) 1));
                        break;
                    }
                } else {
                    nu8.v(r2fVar.H, r2fVar.K0, tL_error, false);
                    w61Var.setText(fj6.M0(2131747363, null));
                    w61Var.setOnClickListener(new j2f(r2fVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
