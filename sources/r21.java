// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r21 implements x89 {
    public final /* synthetic */ s21 a;

    public r21(s21 s21Var) {
        this.a = s21Var;
    }

    @Override // x89
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        s21 s21Var = this.a;
        e eVar = s21Var.f;
        if (s21Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof ov1) && ((ov1) eVar).a() == bgc.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < s21Var.e.size(); i2++) {
            int keyAt = s21Var.e.keyAt(i2);
            TLRPC.Message message = new TLRPC.Message();
            message.dialog_id = eVar.getUserConfig().e();
            message.id = keyAt;
            a87 a87Var = new a87(eVar.getCurrentAccount(), message, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(m99Var);
            eVar.getSendMessagesHelper().r0(a87Var, arrayList, m99Var, false, false, s21Var.f, null);
            i = message.id;
        }
        s21Var.j();
        h31.e();
        gl.e3(new q21(this, m99Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // x89
    public final boolean k() {
        return true;
    }

    @Override // x89
    public final boolean l() {
        return false;
    }

    @Override // x89
    public final boolean t() {
        return false;
    }

    @Override // x89
    public final void r() {
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
