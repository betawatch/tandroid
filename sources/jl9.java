// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class jl9 implements f42 {
    public final /* synthetic */ j22 a;
    public final /* synthetic */ rl9 b;

    public jl9(rl9 rl9Var, j22 j22Var) {
        this.b = rl9Var;
        this.a = j22Var;
    }

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        rl9 rl9Var = this.b;
        if (!isEmpty) {
            rl9Var.Q.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            in9 in9Var = rl9Var.Q;
            z77 z77Var = (z77) arrayList3.get(0);
            in9Var.getClass();
            if (z77Var != null && z77Var.F0() != null) {
                TLRPC.Document F0 = z77Var.F0();
                TLRPC.Message message = z77Var.k;
                in9Var.e2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // f42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // f42
    public final void T() {
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
