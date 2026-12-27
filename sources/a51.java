// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a51 implements ul9 {
    public final /* synthetic */ b51 a;

    public a51(b51 b51Var) {
        this.a = b51Var;
    }

    @Override // ul9
    public final boolean F0() {
        return false;
    }

    @Override // ul9
    public final boolean S() {
        return false;
    }

    @Override // ul9
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        b51 b51Var = this.a;
        e eVar = b51Var.f;
        if (b51Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof rx1) && ((rx1) eVar).a() == mfe.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < b51Var.e.size(); i2++) {
            int keyAt = b51Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            vh7 vh7Var = new vh7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(jm9Var);
            eVar.getSendMessagesHelper().r0(vh7Var, arrayList, jm9Var, false, false, b51Var.f, null);
            i = message.id;
        }
        b51Var.j();
        q51.e();
        an.i3(new z41(this, jm9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // ul9
    public final boolean v() {
        return true;
    }

    @Override // ul9
    public final void x0() {
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
