// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hja extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new hja());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof fz8) {
            fz8 fz8Var = (fz8) obj;
            ((jja) view).b(yfcVar.m, fz8Var.d, fz8Var.e, z);
        } else if (obj instanceof dh7) {
            ((jja) view).a(yfcVar.m, ((dh7) obj).b, true, z);
        }
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new jja(context);
    }
}
