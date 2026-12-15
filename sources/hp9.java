// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class hp9 implements x42 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ pp9 b;

    public hp9(pp9 pp9Var, b32 b32Var) {
        this.b = pp9Var;
        this.a = b32Var;
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        pp9 pp9Var = this.b;
        if (!isEmpty) {
            pp9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            gr9 gr9Var = pp9Var.Q;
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
