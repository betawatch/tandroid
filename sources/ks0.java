// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ks0 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new ks0());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ls0 ls0Var = (ls0) view;
        lcc lccVar = (lcc) yfcVar.H;
        ls0Var.a.setText(lccVar.b);
        ls0Var.b.setText(lccVar.c);
        if (ls0Var.c != z) {
            ls0Var.invalidate();
        }
        ls0Var.c = z;
        ls0Var.setWillNotDraw(!z);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ls0(context);
    }
}
