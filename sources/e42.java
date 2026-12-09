// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e42 implements xe9, j42 {
    public final /* synthetic */ s42 a;

    public /* synthetic */ e42(s42 s42Var) {
        this.a = s42Var;
    }

    @Override // j42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        s42 s42Var = this.a;
        s42Var.d.W(true);
        s42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        Object O;
        s42 s42Var = this.a;
        mf9 adapter = s42Var.L.getAdapter();
        o42 o42Var = s42Var.R;
        if (adapter == o42Var) {
            O = o42Var.E(i);
        } else {
            m42 m42Var = s42Var.Q;
            O = m42Var.O(m42Var.S(i), m42Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        s42Var.d0((r42) view, O);
        return true;
    }

    @Override // j42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
