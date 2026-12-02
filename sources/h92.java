// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        yn9 yn9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            yn9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            t87 t87Var = (t87) arrayList3.get(0);
            yn9Var.getClass();
            if (t87Var != null && t87Var.F0() != null) {
                TLRPC.Document F0 = t87Var.F0();
                TLRPC.Message message = t87Var.k;
                yn9Var.f2(F0, message != null ? message.attachPath : null);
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
            ve4.g(e, true);
        }
    }

    @Override // s42
    public final void T() {
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
