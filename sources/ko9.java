// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ko9 implements b52 {
    public final /* synthetic */ f32 a;
    public final /* synthetic */ so9 b;

    public ko9(so9 so9Var, f32 f32Var) {
        this.b = so9Var;
        this.a = f32Var;
    }

    @Override // b52
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // b52
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        so9 so9Var = this.b;
        if (!isEmpty) {
            so9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            jq9 jq9Var = so9Var.Q;
            pa7 pa7Var = (pa7) arrayList3.get(0);
            jq9Var.getClass();
            if (pa7Var != null && pa7Var.F0() != null) {
                TLRPC.Document F0 = pa7Var.F0();
                TLRPC.Message message = pa7Var.k;
                jq9Var.f2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // b52
    public final void T() {
    }

    @Override // b52
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
