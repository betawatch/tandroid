// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        dp9 dp9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            dp9Var.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            e97 e97Var = (e97) arrayList3.get(0);
            dp9Var.getClass();
            if (e97Var != null && e97Var.F0() != null) {
                TLRPC.Document F0 = e97Var.F0();
                TLRPC.Message message = e97Var.k;
                dp9Var.e2(F0, message != null ? message.attachPath : null);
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
            ef4.g(e, true);
        }
    }

    @Override // s42
    public final void T() {
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
