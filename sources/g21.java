// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g21 implements p69 {
    public final /* synthetic */ h21 a;

    public g21(h21 h21Var) {
        this.a = h21Var;
    }

    @Override // p69
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        h21 h21Var = this.a;
        e eVar = h21Var.f;
        if (h21Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof cv1) && ((cv1) eVar).a() == pdc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < h21Var.e.size(); i2++) {
            int keyAt = h21Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            y57 y57Var = new y57(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(e79Var);
            eVar.getSendMessagesHelper().r0(y57Var, arrayList, e79Var, false, false, h21Var.f, null);
            i = message.id;
        }
        h21Var.j();
        w21.e();
        gl.e3(new f21(this, e79Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    @Override // p69
    public final boolean c() {
        return false;
    }

    @Override // p69
    public final boolean n() {
        return false;
    }

    @Override // p69
    public final void k() {
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
