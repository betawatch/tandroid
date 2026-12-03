// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class h92 implements s42 {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ j92 b;

    public h92(j92 j92Var, w22 w22Var) {
        this.b = j92Var;
        this.a = w22Var;
    }

    @Override // s42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        xn9 xn9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            xn9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            s87 s87Var = (s87) arrayList3.get(0);
            xn9Var.getClass();
            if (s87Var != null && s87Var.F0() != null) {
                TLRPC.Document F0 = s87Var.F0();
                TLRPC.Message message = s87Var.k;
                xn9Var.f2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // s42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // s42
    public final void T() {
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
