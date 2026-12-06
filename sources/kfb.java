// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kfb extends xfc {
    public static final /* synthetic */ int c = 0;
    public ss2 b;

    static {
        xfc.h(new kfb());
    }

    @Override // xfc
    public final void a(ce9 ce9Var, View view, yfc yfcVar) {
        ((sqa) view).l(yfcVar != null && yfcVar.h, false);
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        sqa sqaVar = (sqa) view;
        sqaVar.k(yfcVar.w, (k97) yfcVar.H, false);
        sqaVar.i(yfcVar.e, false);
        sqaVar.l(yfcVar.h, false);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        if (this.b == null) {
            this.b = new ss2(context, nvbVar);
        }
        sqa sqaVar = new sqa(context, this.b, i);
        sqaVar.x0 = true;
        sqaVar.e0 = true;
        return sqaVar;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.r == yfcVar2.r && yfcVar.e == yfcVar2.e && yfcVar.C == yfcVar2.C;
    }
}
