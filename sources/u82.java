// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        hn9 hn9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            hn9Var.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            a87 a87Var = (a87) arrayList3.get(0);
            hn9Var.getClass();
            if (a87Var != null && a87Var.F0() != null) {
                TLRPC.Document F0 = a87Var.F0();
                TLRPC.Message message = a87Var.k;
                hn9Var.e2(F0, message != null ? message.attachPath : null);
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
            ae4.g(e, true);
        }
    }

    @Override // f42
    public final void S() {
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
