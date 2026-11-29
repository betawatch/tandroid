// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f31 implements w69 {
    public final /* synthetic */ g31 a;

    public f31(g31 g31Var) {
        this.a = g31Var;
    }

    @Override // w69
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        g31 g31Var = this.a;
        e eVar = g31Var.f;
        if (g31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof zv1) && ((zv1) eVar).a() == aec.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < g31Var.e.size(); i2++) {
            int keyAt = g31Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            s67 s67Var = new s67(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(l79Var);
            eVar.getSendMessagesHelper().r0(s67Var, arrayList, l79Var, false, false, g31Var.f, null);
            i = message.id;
        }
        g31Var.j();
        v31.e();
        hm.d3(new e31(this, l79Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // w69
    public final boolean b() {
        return true;
    }

    @Override // w69
    public final boolean c() {
        return false;
    }

    @Override // w69
    public final boolean n() {
        return false;
    }

    @Override // w69
    public final void m() {
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
