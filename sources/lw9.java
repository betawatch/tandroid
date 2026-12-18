// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class lw9 implements z52 {
    public final /* synthetic */ d42 a;
    public final /* synthetic */ tw9 b;

    public lw9(tw9 tw9Var, d42 d42Var) {
        this.b = tw9Var;
        this.a = d42Var;
    }

    @Override // z52
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // z52
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        tw9 tw9Var = this.b;
        if (!isEmpty) {
            tw9Var.T.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            ky9 ky9Var = tw9Var.T;
            ug7 ug7Var = (ug7) arrayList3.get(0);
            ky9Var.getClass();
            if (ug7Var != null && ug7Var.F0() != null) {
                TLRPC.Document F0 = ug7Var.F0();
                TLRPC.Message message = ug7Var.k;
                ky9Var.f2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // z52
    public final void Y() {
    }

    @Override // z52
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
