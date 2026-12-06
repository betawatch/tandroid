// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fc4 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new fc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        mc4 mc4Var = (mc4) view;
        mc4Var.b0 = z;
        mc4Var.setHost(mhcVar instanceof ic4 ? (ic4) mhcVar : null);
        if (mc4Var.J0 != 0.0f) {
            mc4Var.J0 = 0.0f;
            mc4Var.invalidate();
        }
        mc4Var.setScrimHidden(false);
        mc4Var.x((k97) yfcVar.H, (ArrayList) yfcVar.I);
        mc4Var.invalidate();
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.H == yfcVar2.H && Objects.equals(yfcVar.I, yfcVar2.I) && yfcVar.j == yfcVar2.j;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new mc4(i, nvbVar, context);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d && yfcVar.C == yfcVar2.C;
    }
}
