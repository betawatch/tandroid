// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o31 implements dc9 {
    public final /* synthetic */ p31 a;

    public o31(p31 p31Var) {
        this.a = p31Var;
    }

    @Override // dc9
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        p31 p31Var = this.a;
        e eVar = p31Var.f;
        if (p31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof hw1) && ((hw1) eVar).a() == djc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < p31Var.e.size(); i2++) {
            int keyAt = p31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            ca7 ca7Var = new ca7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(sc9Var);
            eVar.getSendMessagesHelper().r0(ca7Var, arrayList, sc9Var, false, false, p31Var.f, null);
            i = message.id;
        }
        p31Var.j();
        e41.e();
        am.g3(new n31(this, sc9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // dc9
    public final boolean n() {
        return true;
    }

    @Override // dc9
    public final boolean o() {
        return false;
    }

    @Override // dc9
    public final boolean y() {
        return false;
    }

    @Override // dc9
    public final void t() {
    }

    @Override // dc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
