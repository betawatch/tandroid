// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v32 implements cc9, a42 {
    public final /* synthetic */ j42 a;

    public /* synthetic */ v32(j42 j42Var) {
        this.a = j42Var;
    }

    @Override // a42
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        j42 j42Var = this.a;
        j42Var.d.W(true);
        j42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        Object O;
        j42 j42Var = this.a;
        sc9 adapter = j42Var.L.getAdapter();
        f42 f42Var = j42Var.R;
        if (adapter == f42Var) {
            O = f42Var.E(i);
        } else {
            d42 d42Var = j42Var.Q;
            O = d42Var.O(d42Var.S(i), d42Var.Q(i));
        }
        if (O == null) {
            return false;
        }
        j42Var.d0((i42) view, O);
        return true;
    }

    @Override // a42
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
