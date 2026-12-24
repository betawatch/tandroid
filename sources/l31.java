// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class l31 implements gf9 {
    public final /* synthetic */ m31 a;

    public l31(m31 m31Var) {
        this.a = m31Var;
    }

    @Override // gf9
    public final boolean B() {
        return false;
    }

    @Override // gf9
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        m31 m31Var = this.a;
        e eVar = m31Var.f;
        if (m31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof zv1) && ((zv1) eVar).a() == znc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < m31Var.e.size(); i2++) {
            int keyAt = m31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            fc7 fc7Var = new fc7(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(vf9Var);
            eVar.getSendMessagesHelper().r0(fc7Var, arrayList, vf9Var, false, false, m31Var.f, null);
            i = message.id;
        }
        m31Var.j();
        b41.e();
        bm.h3(new k31(this, vf9Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // gf9
    public final boolean c() {
        return true;
    }

    @Override // gf9
    public final boolean p() {
        return false;
    }

    @Override // gf9
    public final void y() {
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
