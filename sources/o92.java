// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
            zf4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        gr9 gr9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            gr9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xa7 xa7Var = (xa7) arrayList3.get(0);
            gr9Var.getClass();
            if (xa7Var != null && xa7Var.F0() != null) {
                TLRPC.Document F0 = xa7Var.F0();
                TLRPC.Message message = xa7Var.k;
                gr9Var.f2(F0, message != null ? message.attachPath : null);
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
