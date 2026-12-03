// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e31 implements r99 {
    public final /* synthetic */ f31 a;

    public e31(f31 f31Var) {
        this.a = f31Var;
    }

    @Override // r99
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        f31 f31Var = this.a;
        e eVar = f31Var.f;
        if (f31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof cw1) && ((cw1) eVar).a() == ygc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < f31Var.e.size(); i2++) {
            int keyAt = f31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            u87 u87Var = new u87(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ga9Var);
            eVar.getSendMessagesHelper().r0(u87Var, arrayList, ga9Var, false, false, f31Var.f, null);
            i = message.id;
        }
        f31Var.j();
        u31.e();
        pl.f3(new d31(this, ga9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // r99
    public final boolean l() {
        return true;
    }

    @Override // r99
    public final boolean m() {
        return false;
    }

    @Override // r99
    public final boolean u() {
        return false;
    }

    @Override // r99
    public final void r() {
    }

    @Override // r99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
