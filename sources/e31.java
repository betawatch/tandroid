// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e31 implements ya9 {
    public final /* synthetic */ f31 a;

    public e31(f31 f31Var) {
        this.a = f31Var;
    }

    @Override // ya9
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        f31 f31Var = this.a;
        e eVar = f31Var.f;
        if (f31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof bw1) && ((bw1) eVar).a() == nic.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < f31Var.e.size(); i2++) {
            int keyAt = f31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            e97 e97Var = new e97(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(nb9Var);
            eVar.getSendMessagesHelper().r0(e97Var, arrayList, nb9Var, false, false, f31Var.f, null);
            i = message.id;
        }
        f31Var.j();
        u31.e();
        pl.f3(new d31(this, nb9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // ya9
    public final boolean k() {
        return true;
    }

    @Override // ya9
    public final boolean m() {
        return false;
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }

    @Override // ya9
    public final void s() {
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
