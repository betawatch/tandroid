// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class kr9 implements r42 {
    public final /* synthetic */ u22 a;
    public final /* synthetic */ sr9 b;

    public kr9(sr9 sr9Var, u22 u22Var) {
        this.b = sr9Var;
        this.a = u22Var;
    }

    @Override // r42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // r42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        sr9 sr9Var = this.b;
        if (!isEmpty) {
            sr9Var.Q.f2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            ht9 ht9Var = sr9Var.Q;
            fc7 fc7Var = (fc7) arrayList3.get(0);
            ht9Var.getClass();
            if (fc7Var != null && fc7Var.I0() != null) {
                TLRPC.Document I0 = fc7Var.I0();
                TLRPC.Message message = fc7Var.k;
                ht9Var.g2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // r42
    public final void S() {
    }

    @Override // r42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
