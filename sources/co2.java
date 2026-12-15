// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class co2 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new co2());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        view.requestLayout();
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        do2 do2Var = new do2(context, yxbVar, (byte) 0);
        do2Var.setIsSingleCell(true);
        do2Var.setViewType(35);
        return do2Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
