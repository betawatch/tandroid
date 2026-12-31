// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m31 implements b99 {
    public final /* synthetic */ n31 a;

    public m31(n31 n31Var) {
        this.a = n31Var;
    }

    @Override // b99
    public final boolean C0() {
        return false;
    }

    @Override // b99
    public final boolean O1() {
        return false;
    }

    @Override // b99
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        n31 n31Var = this.a;
        e eVar = n31Var.f;
        if (n31Var.e == null) {
            return;
        }
        boolean z3 = (eVar instanceof wu1) && ((wu1) eVar).a() == zhf.h(eVar.getCurrentAccount()).e();
        int i = 0;
        for (int i2 = 0; i2 < n31Var.e.size(); i2++) {
            int keyAt = n31Var.e.keyAt(i2);
            thc thcVar = new thc();
            thcVar.dialog_id = eVar.getUserConfig().e();
            thcVar.id = keyAt;
            z77 z77Var = new z77(eVar.getCurrentAccount(), thcVar, false, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(p99Var);
            eVar.getSendMessagesHelper().r0(z77Var, arrayList, p99Var, false, false, n31Var.f, null);
            i = thcVar.id;
        }
        n31Var.j();
        c41.e();
        pm.i3(new l31(this, p99Var, !z3, eVar.getCurrentAccount(), i), 300L);
    }

    @Override // b99
    public final boolean p0() {
        return true;
    }

    @Override // b99
    public final void p1() {
    }

    @Override // b99
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
