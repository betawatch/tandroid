// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u32 implements af9, z32 {
    public final /* synthetic */ i42 a;

    public /* synthetic */ u32(i42 i42Var) {
        this.a = i42Var;
    }

    @Override // z32
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        i42 i42Var = this.a;
        i42Var.d.V(true);
        i42Var.b0.R0(tL_userContact_old2, z, i, j);
    }

    @Override // af9
    public final boolean f(int i, View view) {
        Object O;
        i42 i42Var = this.a;
        of9 adapter = i42Var.O.getAdapter();
        e42 e42Var = i42Var.U;
        if (adapter == e42Var) {
            O = e42Var.E(i);
        } else {
            c42 c42Var = i42Var.T;
            O = c42Var.O(c42Var.S(i), c42Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        i42Var.e0((h42) view, O);
        return true;
    }

    @Override // z32
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
