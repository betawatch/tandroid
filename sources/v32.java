// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v32 implements sg9, a42 {
    public final /* synthetic */ j42 a;

    public /* synthetic */ v32(j42 j42Var) {
        this.a = j42Var;
    }

    @Override // a42
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        j42 j42Var = this.a;
        j42Var.d.W(true);
        j42Var.b0.R0(tL_userContact_old2, z, i, j);
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        Object O;
        j42 j42Var = this.a;
        gh9 adapter = j42Var.O.getAdapter();
        f42 f42Var = j42Var.U;
        if (adapter == f42Var) {
            O = f42Var.E(i);
        } else {
            d42 d42Var = j42Var.T;
            O = d42Var.O(d42Var.S(i), d42Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        j42Var.e0((i42) view, O);
        return true;
    }

    @Override // a42
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
