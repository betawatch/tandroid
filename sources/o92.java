// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
            lf4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        cq9 cq9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            cq9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            ca7 ca7Var = (ca7) arrayList3.get(0);
            cq9Var.getClass();
            if (ca7Var != null && ca7Var.F0() != null) {
                TLRPC.Document F0 = ca7Var.F0();
                TLRPC.Message message = ca7Var.k;
                cq9Var.f2(F0, message != null ? message.attachPath : null);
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
