// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g41 implements gk9 {
    public final /* synthetic */ h41 a;

    public g41(h41 h41Var) {
        this.a = h41Var;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        return false;
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        h41 h41Var = this.a;
        e eVar = h41Var.f;
        if (h41Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof zw1) && ((zw1) eVar).a() == ztc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < h41Var.e.size(); i2++) {
            int keyAt = h41Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            ug7 ug7Var = new ug7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(vk9Var);
            eVar.getSendMessagesHelper().r0(ug7Var, arrayList, vk9Var, false, false, h41Var.f, null);
            i = message.id;
        }
        h41Var.j();
        w41.e();
        cm.g3(new f41(this, vk9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // gk9
    public final void O() {
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
