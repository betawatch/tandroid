// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class f92 implements r42 {
    public final /* synthetic */ v22 a;
    public final /* synthetic */ h92 b;

    public f92(h92 h92Var, v22 v22Var) {
        this.b = h92Var;
        this.a = v22Var;
    }

    @Override // r42
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.n1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // r42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        mq9 mq9Var = this.b.N;
        if (!arrayList.isEmpty()) {
            mq9Var.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xa7 xa7Var = (xa7) arrayList3.get(0);
            mq9Var.getClass();
            if (xa7Var != null && xa7Var.I0() != null) {
                TLRPC.Document I0 = xa7Var.I0();
                TLRPC.Message message = xa7Var.k;
                mq9Var.h2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // r42
    public final void Z() {
    }

    @Override // r42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
