// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ln2 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new ln2());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        view.requestLayout();
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        mn2 mn2Var = new mn2(context, nvbVar, (byte) 0);
        mn2Var.setIsSingleCell(true);
        mn2Var.setViewType(35);
        return mn2Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
