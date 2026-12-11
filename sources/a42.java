// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a42 implements oe9, f42 {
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

    @Override // oe9
    public final boolean d(int i, View view) {
        Object O;
        o42 o42Var = this.a;
        df9 adapter = o42Var.L.getAdapter();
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
        o42Var.d0((n42) view, O);
        return true;
    }

    @Override // f42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
