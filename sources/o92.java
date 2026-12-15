// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class o92 implements x42 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ q92 b;

    public o92(q92 q92Var, b32 b32Var) {
        this.b = q92Var;
        this.a = b32Var;
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        jr9 jr9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            jr9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            ab7 ab7Var = (ab7) arrayList3.get(0);
            jr9Var.getClass();
            if (ab7Var != null && ab7Var.F0() != null) {
                TLRPC.Document F0 = ab7Var.F0();
                TLRPC.Message message = ab7Var.k;
                jr9Var.f2(F0, message != null ? message.attachPath : null);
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
