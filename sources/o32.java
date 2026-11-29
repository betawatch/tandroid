// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o32 implements k99, t32 {
    public final /* synthetic */ c42 a;

    public /* synthetic */ o32(c42 c42Var) {
        this.a = c42Var;
    }

    @Override // t32
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        c42 c42Var = this.a;
        c42Var.b.a(true);
        c42Var.K.b(tL_userContact_old2, z, i, j);
    }

    @Override // k99
    public final boolean d(int i, View view) {
        Object O;
        c42 c42Var = this.a;
        aa9 adapter = c42Var.s.getAdapter();
        y32 y32Var = c42Var.G;
        if (adapter == y32Var) {
            O = y32Var.E(i);
        } else {
            w32 w32Var = c42Var.F;
            O = w32Var.O(w32Var.S(i), w32Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        c42Var.P((b42) view, O);
        return true;
    }

    @Override // t32
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
