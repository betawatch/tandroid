// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j31 implements hb9 {
    public final /* synthetic */ k31 a;

    public j31(k31 k31Var) {
        this.a = k31Var;
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    @Override // hb9
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        k31 k31Var = this.a;
        e eVar = k31Var.f;
        if (k31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof gw1) && ((gw1) eVar).a() == uic.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < k31Var.e.size(); i2++) {
            int keyAt = k31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            k97 k97Var = new k97(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(wb9Var);
            eVar.getSendMessagesHelper().r0(k97Var, arrayList, wb9Var, false, false, k31Var.f, null);
            i = message.id;
        }
        k31Var.j();
        z31.e();
        ul.f3(new i31(this, wb9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        return false;
    }

    @Override // hb9
    public final void z() {
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
