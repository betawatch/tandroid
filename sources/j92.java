// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class j92 implements r42 {
    public final /* synthetic */ u22 a;
    public final /* synthetic */ l92 b;

    public j92(l92 l92Var, u22 u22Var) {
        this.b = l92Var;
        this.a = u22Var;
    }

    @Override // r42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // r42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        ht9 ht9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            ht9Var.f2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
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
