// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r52 implements fn9, w52 {
    public final /* synthetic */ f62 a;

    public /* synthetic */ r52(f62 f62Var) {
        this.a = f62Var;
    }

    @Override // w52
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        f62 f62Var = this.a;
        f62Var.d.V(true);
        f62Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        Object O;
        f62 f62Var = this.a;
        un9 adapter = f62Var.O.getAdapter();
        b62 b62Var = f62Var.U;
        if (adapter == b62Var) {
            O = b62Var.E(i);
        } else {
            z52 z52Var = f62Var.T;
            O = z52Var.O(z52Var.S(i), z52Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        f62Var.d0((e62) view, O);
        return true;
    }

    @Override // w52
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
