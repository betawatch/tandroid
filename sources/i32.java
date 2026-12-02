// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements kb9, n32 {
    public final /* synthetic */ w32 a;

    public /* synthetic */ i32(w32 w32Var) {
        this.a = w32Var;
    }

    @Override // n32
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        w32 w32Var = this.a;
        w32Var.d.W(true);
        w32Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        Object O;
        w32 w32Var = this.a;
        cc9 adapter = w32Var.L.getAdapter();
        s32 s32Var = w32Var.R;
        if (adapter == s32Var) {
            O = s32Var.E(i);
        } else {
            q32 q32Var = w32Var.Q;
            O = q32Var.O(q32Var.S(i), q32Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        w32Var.d0((v32) view, O);
        return true;
    }

    @Override // n32
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
