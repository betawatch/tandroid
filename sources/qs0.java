// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class qs0 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new qs0());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        rs0 rs0Var = (rs0) view;
        zec zecVar = (zec) gicVar.H;
        rs0Var.a.setText(zecVar.b);
        rs0Var.b.setText(zecVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new rs0(context);
    }
}
