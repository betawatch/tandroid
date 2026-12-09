// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o31 implements mc9 {
    public final /* synthetic */ p31 a;

    public o31(p31 p31Var) {
        this.a = p31Var;
    }

    @Override // mc9
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        p31 p31Var = this.a;
        e eVar = p31Var.f;
        if (p31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof kw1) && ((kw1) eVar).a() == njc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < p31Var.e.size(); i2++) {
            int keyAt = p31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            pa7 pa7Var = new pa7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(bd9Var);
            eVar.getSendMessagesHelper().r0(pa7Var, arrayList, bd9Var, false, false, p31Var.f, null);
            i = message.id;
        }
        p31Var.j();
        e41.e();
        bm.g3(new n31(this, bd9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        return false;
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }

    @Override // mc9
    public final void s() {
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
