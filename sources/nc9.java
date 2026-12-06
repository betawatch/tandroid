// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nc9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new nc9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ta7 ta7Var = (ta7) view;
        ta7Var.a((TLObject) yfcVar.H, yfcVar.A, true);
        ta7Var.setOnClickListener(yfcVar.E);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.C == yfcVar2.C;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        ta7 ta7Var = new ta7(context);
        ta7Var.setBackground(svb.M0(false));
        return ta7Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.C == yfcVar2.C;
    }
}
