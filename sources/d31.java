// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d31 implements q99 {
    public final /* synthetic */ e31 a;

    public d31(e31 e31Var) {
        this.a = e31Var;
    }

    @Override // q99
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        e31 e31Var = this.a;
        e eVar = e31Var.f;
        if (e31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof bw1) && ((bw1) eVar).a() == ygc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < e31Var.e.size(); i2++) {
            int keyAt = e31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            t87 t87Var = new t87(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(fa9Var);
            eVar.getSendMessagesHelper().r0(t87Var, arrayList, fa9Var, false, false, e31Var.f, null);
            i = message.id;
        }
        e31Var.j();
        t31.e();
        ol.e3(new c31(this, fa9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // q99
    public final boolean l() {
        return true;
    }

    @Override // q99
    public final boolean m() {
        return false;
    }

    @Override // q99
    public final boolean u() {
        return false;
    }

    @Override // q99
    public final void r() {
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
