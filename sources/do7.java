// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class do7 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new do7());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        eo7 eo7Var = (eo7) view;
        eo7Var.a(yfcVar.d, yfcVar.A, (ufb) yfcVar.H);
        eo7Var.b(yfcVar.e, false);
        boolean z2 = yfcVar.f;
        if (eo7Var.h != z2) {
            eo7Var.h = z2;
            eo7Var.G.a(z2);
            eo7Var.invalidate();
        }
        eo7Var.setOnCheckboxClick(yfcVar.E);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new eo7(context, nvbVar);
    }
}
