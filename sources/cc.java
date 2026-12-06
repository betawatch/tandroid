// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cc extends xfc {
    static {
        xfc.h(new cc());
    }

    public static yfc i(int i, String str, String str2) {
        yfc L = yfc.L(cc.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((dc) view).a(yfcVar.k, yfcVar.m, yfcVar.n);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new dc(nvbVar, context, false);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
