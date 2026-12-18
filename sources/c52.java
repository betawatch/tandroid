// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c52 implements rm9, h52 {
    public final /* synthetic */ q52 a;

    public /* synthetic */ c52(q52 q52Var) {
        this.a = q52Var;
    }

    @Override // h52
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        q52 q52Var = this.a;
        q52Var.d.V(true);
        q52Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        Object O;
        q52 q52Var = this.a;
        gn9 adapter = q52Var.O.getAdapter();
        m52 m52Var = q52Var.U;
        if (adapter == m52Var) {
            O = m52Var.E(i);
        } else {
            k52 k52Var = q52Var.T;
            O = k52Var.O(k52Var.S(i), k52Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        q52Var.d0((p52) view, O);
        return true;
    }

    @Override // h52
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
