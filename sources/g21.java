// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g21 implements v79 {
    public final /* synthetic */ h21 a;

    public g21(h21 h21Var) {
        this.a = h21Var;
    }

    @Override // v79
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        h21 h21Var = this.a;
        e eVar = h21Var.f;
        if (h21Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof cv1) && ((cv1) eVar).a() == wec.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < h21Var.e.size(); i2++) {
            int keyAt = h21Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            a77 a77Var = new a77(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(k89Var);
            eVar.getSendMessagesHelper().r0(a77Var, arrayList, k89Var, false, false, h21Var.f, null);
            i = message.id;
        }
        h21Var.j();
        w21.e();
        hl.e3(new f21(this, k89Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // v79
    public final boolean b() {
        return true;
    }

    @Override // v79
    public final boolean c() {
        return false;
    }

    @Override // v79
    public final boolean q() {
        return false;
    }

    @Override // v79
    public final void n() {
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
