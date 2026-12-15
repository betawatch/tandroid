// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class op9 implements x42 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ wp9 b;

    public op9(wp9 wp9Var, b32 b32Var) {
        this.b = wp9Var;
        this.a = b32Var;
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        wp9 wp9Var = this.b;
        if (!isEmpty) {
            wp9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            mr9 mr9Var = wp9Var.Q;
            db7 db7Var = (db7) arrayList3.get(0);
            mr9Var.getClass();
            if (db7Var != null && db7Var.F0() != null) {
                TLRPC.Document F0 = db7Var.F0();
                TLRPC.Message message = db7Var.k;
                mr9Var.f2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // x42
    public final void T() {
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
