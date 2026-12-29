// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class g92 implements s42 {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ i92 b;

    public g92(i92 i92Var, w22 w22Var) {
        this.b = i92Var;
        this.a = w22Var;
    }

    @Override // s42
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.n1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // s42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        fs9 fs9Var = this.b.N;
        if (!arrayList.isEmpty()) {
            fs9Var.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            dc7 dc7Var = (dc7) arrayList3.get(0);
            fs9Var.getClass();
            if (dc7Var != null && dc7Var.I0() != null) {
                TLRPC.Document I0 = dc7Var.I0();
                TLRPC.Message message = dc7Var.k;
                fs9Var.h2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // s42
    public final void a0() {
    }

    @Override // s42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
