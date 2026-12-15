// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o31 implements fd9 {
    public final /* synthetic */ p31 a;

    public o31(p31 p31Var) {
        this.a = p31Var;
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        p31 p31Var = this.a;
        e eVar = p31Var.f;
        if (p31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof gw1) && ((gw1) eVar).a() == wkc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < p31Var.e.size(); i2++) {
            int keyAt = p31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            xa7 xa7Var = new xa7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ud9Var);
            eVar.getSendMessagesHelper().r0(xa7Var, arrayList, ud9Var, false, false, p31Var.f, null);
            i = message.id;
        }
        p31Var.j();
        e41.e();
        bm.g3(new n31(this, ud9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // fd9
    public final boolean n() {
        return true;
    }

    @Override // fd9
    public final boolean o() {
        return false;
    }

    @Override // fd9
    public final boolean x() {
        return false;
    }

    @Override // fd9
    public final void v() {
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
