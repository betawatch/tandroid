// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class mp9 implements x42 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ up9 b;

    public mp9(up9 up9Var, b32 b32Var) {
        this.b = up9Var;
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
        up9 up9Var = this.b;
        if (!isEmpty) {
            up9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            kr9 kr9Var = up9Var.Q;
            bb7 bb7Var = (bb7) arrayList3.get(0);
            kr9Var.getClass();
            if (bb7Var != null && bb7Var.F0() != null) {
                TLRPC.Document F0 = bb7Var.F0();
                TLRPC.Message message = bb7Var.k;
                kr9Var.f2(F0, message != null ? message.attachPath : null);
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
