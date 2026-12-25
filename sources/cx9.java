// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cx9 implements u62 {
    public final /* synthetic */ y42 a;
    public final /* synthetic */ kx9 b;

    public cx9(kx9 kx9Var, y42 y42Var) {
        this.b = kx9Var;
        this.a = y42Var;
    }

    @Override // u62
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // u62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        kx9 kx9Var = this.b;
        if (!isEmpty) {
            kx9Var.T.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            az9 az9Var = kx9Var.T;
            qh7 qh7Var = (qh7) arrayList3.get(0);
            az9Var.getClass();
            if (qh7Var != null && qh7Var.I0() != null) {
                TLRPC.Document I0 = qh7Var.I0();
                TLRPC.Message message = qh7Var.k;
                az9Var.h2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // u62
    public final void Y() {
    }

    @Override // u62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
