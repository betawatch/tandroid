// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cy9 implements w62 {
    public final /* synthetic */ a52 a;
    public final /* synthetic */ ly9 b;

    public cy9(ly9 ly9Var, a52 a52Var) {
        this.b = ly9Var;
        this.a = a52Var;
    }

    @Override // w62
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // w62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        ly9 ly9Var = this.b;
        if (!isEmpty) {
            ly9Var.T.f2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            b0a b0aVar = ly9Var.T;
            fi7 fi7Var = (fi7) arrayList3.get(0);
            b0aVar.getClass();
            if (fi7Var != null && fi7Var.I0() != null) {
                TLRPC.Document I0 = fi7Var.I0();
                TLRPC.Message message = fi7Var.k;
                b0aVar.g2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // w62
    public final void Y() {
    }

    @Override // w62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
