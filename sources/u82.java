// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class u82 implements f42 {
    public final /* synthetic */ j22 a;
    public final /* synthetic */ w82 b;

    public u82(w82 w82Var, j22 j22Var) {
        this.b = w82Var;
        this.a = j22Var;
    }

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        in9 in9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            in9Var.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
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
            this.b.d.k1.startActivityForResult(intent, 21);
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
