// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a42 implements uf9, f42 {
    public final /* synthetic */ o42 a;

    public /* synthetic */ a42(o42 o42Var) {
        this.a = o42Var;
    }

    @Override // f42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        o42 o42Var = this.a;
        o42Var.d.W(true);
        o42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        Object O;
        o42 o42Var = this.a;
        jg9 adapter = o42Var.L.getAdapter();
        k42 k42Var = o42Var.R;
        if (adapter == k42Var) {
            O = k42Var.E(i);
        } else {
            i42 i42Var = o42Var.Q;
            O = i42Var.O(i42Var.S(i), i42Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        o42Var.e0((n42) view, O);
        return true;
    }

    @Override // f42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
